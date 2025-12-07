package finder;

import javax.swing.;
import java.awt.;
import java.net.URI;

public class Main extends JFrame {
private Color bg = Color.black;
private Color fg = Color.decode("#00FF88");
private Font mono = new Font("Consolas", Font.PLAIN, 16);

public Main() {  
    setTitle("Finder v3.0");  
    setSize(760, 260);  
    setLocationRelativeTo(null);  
    getContentPane().setBackground(bg);  
    setLayout(null);  
    setDefaultCloseOperation(EXIT_ON_CLOSE);  

    GlitchLabel title = new GlitchLabel(">> INPUT CODE FRAGMENT <<", 220);  
    title.setBounds(20, 8, 500, 30);  
    add(title);  

    JTextField codeField = new JTextField();  
    codeField.setBounds(20, 50, 560, 36);  
    styleField(codeField);  
    add(codeField);  

    JButton openBtn = new JButton("DECODE & OPEN");  
    openBtn.setBounds(20, 100, 220, 42);  
    styleButton(openBtn);  
    add(openBtn);  

    JButton listBtn = new JButton("FRAGMENT ARCHIVE");  
    listBtn.setBounds(260, 100, 220, 42);  
    styleButton(listBtn);  
    add(listBtn);  

    JLabel status = new JLabel("STATUS: idle");  
    status.setFont(mono);  
    status.setForeground(fg);  
    status.setBounds(20, 160, 400, 24);  
    add(status);  

    openBtn.addActionListener(e -> {  
        String input = codeField.getText().trim();  
        if (input.isEmpty()) { JOptionPane.showMessageDialog(this, "NO CODE ENTERED."); return; }  
        if ("ACCESS-7".equalsIgnoreCase(input)) {  
            JOptionPane.showMessageDialog(this, "SECRET PROTOCOL ENGAGED.");  
            SecretFragments.unlock();  
        }  
        decryptAndOpen(input, status);  
    });  
    listBtn.addActionListener(e -> {  
        new codes(this);  
    });  

      
    setVisible(true);  
}  

private void styleField(JTextField f) {  
    f.setBackground(bg);  
    f.setForeground(fg);  
    f.setFont(mono);  
    f.setCaretColor(fg);  
    f.setBorder(BorderFactory.createLineBorder(fg));  
}  

private void styleButton(JButton b) {  
    b.setBackground(new Color(20,20,20));  
    b.setForeground(fg);  
    b.setFont(mono);  
    b.setFocusPainted(false);  
    b.setBorder(BorderFactory.createLineBorder(fg));  
}  
private void decryptAndOpen(String code, JLabel status) {  
    JDialog dlg = new JDialog(this, "DECRYPTING...", true);  
    dlg.setSize(420, 90);  
    dlg.setLocationRelativeTo(this);  
    dlg.setLayout(new BorderLayout());  
    dlg.getContentPane().setBackground(bg);  

    JLabel out = new JLabel("", SwingConstants.CENTER);  
    out.setFont(new Font("Consolas", Font.BOLD, 18));  
    out.setForeground(fg);  
    dlg.add(out, BorderLayout.CENTER);  

    new Thread(() -> {  
        StringBuilder shown = new StringBuilder();  
        for (int i=0;i<code.length();i++) {  
            shown.append(code.charAt(i));  
            final String s = shown.toString();  
            SwingUtilities.invokeLater(() -> out.setText(s));  
            try { Thread.sleep(180); } catch (InterruptedException ignored) {}  
        }  
        try { Thread.sleep(350); } catch (InterruptedException ignored) {}  
        dlg.dispose();  
        try {  
            Desktop.getDesktop().browse(new URI("https://www.youtube.com/watch?v=" + code));  
        } catch (Exception ex) {  
            SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(this, "FAILED TO OPEN LINK."));  
        }  
    }).start();  

    dlg.setVisible(true);  
}  

public static void main(String[] args) {  
    SwingUtilities.invokeLater(() -> new BootScreen());  
}

}