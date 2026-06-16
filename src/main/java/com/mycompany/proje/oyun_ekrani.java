/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.proje;
import javax.swing.JOptionPane;
import java.awt.FlowLayout;
import java.awt.Font;
import java.io.BufferedReader;
import javax.swing.JLabel;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Random;
import javax.swing.Timer;
import java.util.Scanner;
import javax.swing.ImageIcon;
import javax.swing.table.DefaultTableModel;


/**
 *
 * @author acer
 */
public class oyun_ekrani extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(oyun_ekrani.class.getName());

    /**
     * Creates new form oyun_ekrani
     */
    Timer timer;
    int kronometre = 0;
    boolean duraklat = false;
    int adet=0;
    int sayac=0;
    
    public oyun_ekrani() {
        
        initComponents();
        jTabbedPane1.setEnabledAt(1,false);
        jTextField1.setText("");
        jTextField2.setText("");
        jTextField3.setText("");
        pngler.setText("");
        txtlog.setText("");
        txtSkor.setText("");
        jButton2.setText("harf tahmin et");
                jButton3.setText("kelime tahmin et");
                        jButton4.setText("temizle");   
                        jButton5.setText("temizle");
      
    timer = new Timer(1000, this::timerMetot); 
    
    skorlariTabloyaYukle();
    loglariTabloyaYukle();
        
  

        
    }private void skorlariTabloyaYukle() {
    String[] sutunlar = {"Tarih / Saat", "Bitirme Süresi", "Oyun Sonucu"};
 DefaultTableModel model = new DefaultTableModel(sutunlar, 0);
  File dosya = new File("C:\\p2Oyun\\TXTDosyalar\\oyunlar.txt");
    
    if (dosya.exists()) {
        try (BufferedReader br = new BufferedReader(new FileReader(dosya))) {
            String satir;
            while ((satir = br.readLine()) != null) {
                if (!satir.trim().isEmpty()) {
                    try {
                        String tarih = satir.substring(satir.indexOf("[") + 1, satir.indexOf("]"));
                        String sureKismi = satir.substring(satir.indexOf("Süre:") + 5, satir.indexOf("->")).trim();
                        String durumKismi = satir.substring(satir.indexOf("durum:") + 6).trim();
                        
                        Object[] veriSatiri = {tarih, sureKismi, durumKismi};
                        model.addRow(veriSatiri);
                    } catch (Exception e) {
                       
                    }
                }
            }
        } catch (Exception e) {
           e.printStackTrace();
        }
    }
    jTable2.setModel(model); 
}

private void loglariTabloyaYukle() {
    String[] sutunlar = {"Zaman ve İşlem Detayı"};
   
   DefaultTableModel model = new DefaultTableModel(sutunlar, 0);
File dosya = new File("C:\\p2Oyun\\TXTDosyalar\\log.txt");
    
    if (dosya.exists()) {
        try (BufferedReader br = new BufferedReader(new FileReader(dosya))) {
            String satir;
            while ((satir = br.readLine()) != null) {
                if (!satir.trim().isEmpty()) {
                    Object[] veriSatiri = {satir.trim()};
                    model.addRow(veriSatiri);
                }
            }
        } catch (Exception e) {
           e.printStackTrace();
        }
    }
    jTable3.setModel(model); 
}
    private void oyundurumu(String durum) {
   
File dosya = new File("C:\\p2Oyun\\TXTDosyalar\\oyunlar.txt");
  Date tarihDetay = new Date();
   SimpleDateFormat gorunum = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
    String kayitSatiri = "[" + gorunum.format(tarihDetay) + "] Süre: " + kronometre + " sn -> durum: " + durum + "\n";
    
    try {
        if (!dosya.exists()) {
            dosya.createNewFile();
        }
        
      FileWriter fw = new FileWriter(dosya, true);
       BufferedWriter bw = new BufferedWriter(fw);
        bw.write(kayitSatiri);
        bw.close(); 
        skorlariTabloyaYukle(); 
        
    } catch (Exception e) {
        e.printStackTrace();
    }
 
}
    private void logetiketi(String etiket) {
    Date tarihdetay = new Date();
    

    SimpleDateFormat gorunum= new SimpleDateFormat("yyyy/MM/dd HH:m:ss");
    String formatliZaman = gorunum.format(tarihdetay);

    
    String logSatiri = "{" + formatliZaman + "} -> " + etiket + "\n";
    File dosya = new File("C:\\p2Oyun\\TXTDosyalar\\log.txt");

  
    try {

        if (!dosya.exists()) {
            dosya.createNewFile();
        }
        
        FileWriter fw = new FileWriter(dosya, true); 
        BufferedWriter bw = new BufferedWriter(fw);
        
        bw.write(logSatiri);
        
     
        bw.close();
  
        
        System.out.println("Log kaydedildi: " + logSatiri.trim());
        loglariTabloyaYukle();
    } catch (Exception e) {
    e.printStackTrace();
    }
}private void timerMetot(java.awt.event.ActionEvent e) {
        if (!duraklat) {
            kronometre++;
            jLabel3.setText("Süre: " + kronometre+ " sn");
        }
    }

    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jTextField1 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        pngler = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jButton4 = new javax.swing.JButton();
        txtSkor = new javax.swing.JTextField();
        jPanel7 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTable3 = new javax.swing.JTable();
        jButton5 = new javax.swing.JButton();
        txtlog = new javax.swing.JTextField();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenuItem2 = new javax.swing.JMenuItem();
        jMenuItem3 = new javax.swing.JMenuItem();
        jMenuItem4 = new javax.swing.JMenuItem();

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jTextField1.setText("........................");

        jButton1.setText("oyuna başla");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton1)
                .addGap(18, 18, 18)
                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(577, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(62, 62, 62)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(204, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("giriş ekranı", jPanel1);

        jTextField2.setText("jTextField2");
        jTextField2.addActionListener(this::jTextField2ActionPerformed);

        jTextField3.setText("jTextField3");

        pngler.setText("jLabel3");

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 205, Short.MAX_VALUE)
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        jButton2.setText("jButton2");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        jButton3.setText("jButton3");
        jButton3.addActionListener(this::jButton3ActionPerformed);

        jLabel3.setText("jLabel3");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(91, 91, 91)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton2)
                    .addComponent(jButton3))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(pngler, javax.swing.GroupLayout.PREFERRED_SIZE, 241, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 74, Short.MAX_VALUE)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 184, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pngler, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 61, Short.MAX_VALUE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(7, 7, 7)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2))
                .addGap(18, 18, 18)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton3))
                .addGap(40, 40, 40))
        );

        jTabbedPane1.addTab("adam asmaca", jPanel5);

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(jTable2);

        jButton4.setText("jButton4");
        jButton4.addActionListener(this::jButton4ActionPerformed);

        txtSkor.setText("jTextField4");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(307, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtSkor, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(236, 236, 236))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton4)
                    .addComponent(txtSkor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(44, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("eski skorları görüntüle", jPanel8);

        jTable3.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane3.setViewportView(jTable3);

        jButton5.setText("jButton5");
        jButton5.addActionListener(this::jButton5ActionPerformed);

        txtlog.setText("jTextField5");

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 452, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(307, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton5)
                .addGap(18, 18, 18)
                .addComponent(txtlog, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(65, 65, 65))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton5)
                    .addComponent(txtlog, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(95, 95, 95))
        );

        jTabbedPane1.addTab("logları görüntüle", jPanel7);

        jMenu1.setText("seçenekler");

        jMenuItem2.setText("oyunu yeniden başlat");
        jMenuItem2.addActionListener(this::jMenuItem2ActionPerformed);
        jMenu1.add(jMenuItem2);

        jMenuItem3.setText("duraklat");
        jMenuItem3.addActionListener(this::jMenuItem3ActionPerformed);
        jMenu1.add(jMenuItem3);

        jMenuItem4.setText("devam et");
        jMenuItem4.addActionListener(this::jMenuItem4ActionPerformed);
        jMenu1.add(jMenuItem4);

        jMenuBar1.add(jMenu1);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 765, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 324, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jMenuItem2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem2ActionPerformed
        // TODO add your handling code here:
        timer.start();
    logetiketi("Menü Kullanıldı: Oyun yeni bir kelimeyle yeniden başlatıldı.");

  
    kronometre = 0; 
    sayac=0;
    jTextField2.setText(""); 
    jTextField3.setText(""); 

   
    pngler.setIcon(null); 
    pngler.setText("");
    String secilenKelime = "";
  ArrayList<String> kelimeler = new ArrayList<>();
    
    try (BufferedReader br = new BufferedReader(new FileReader("C:\\p2Oyun\\TXTDosyalar\\kelimeler.txt"))) {
        String satir;
        while ((satir = br.readLine()) != null) {
            if (!satir.trim().isEmpty()) {
                kelimeler.add(satir.trim().toUpperCase(Locale.forLanguageTag("TR")));
            }
        }
    } catch (IOException ex) {
        System.out.println("kelimeler.txt bulunamadı, yedek kelime yükleniyor.");
    }

    if (!kelimeler.isEmpty()) {
     
        secilenKelime = kelimeler.get(new Random().nextInt(kelimeler.size()));
    } else {
        secilenKelime = "bilgisayar"; 
    }

    jPanel6.removeAll(); 
    jPanel6.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 20));

    for (int i = 0; i < secilenKelime.length(); i++) {
        JLabel lblHarf = new JLabel("*"); 
        lblHarf.setFont(new Font("Arial",Font.BOLD, 26));
        lblHarf.setName(String.valueOf(secilenKelime.charAt(i))); 
        jPanel6.add(lblHarf);
    }
    
    jPanel6.revalidate();
    jPanel6.repaint();
    
JOptionPane.showMessageDialog(this, "Oyun yeniden başlatılıyor! Yeni kelimeniz hazır, başarılar.");
    
    }//GEN-LAST:event_jMenuItem2ActionPerformed

    private void jMenuItem3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem3ActionPerformed
        // TODO add your handling code here:
        duraklat = true; 
    logetiketi("Menü Kullanıldı: Oyun duraklatıldı."); 
 JOptionPane.showMessageDialog(this, "Oyun duraklatıldı. Devam etmek için Devam Et butonuna tıklayın.");
jTextField2.setEnabled(false);
jTextField3.setEnabled(false);

    }//GEN-LAST:event_jMenuItem3ActionPerformed

    private void jMenuItem4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem4ActionPerformed
        // TODO add your handling code here:
        duraklat = false; 
    logetiketi("Menü Kullanıldı: Oyuna devam ediliyor."); 
 JOptionPane.showMessageDialog(this, "Oyun devam ediyor!");
 jTextField2.setEnabled(true);
jTextField3.setEnabled(true);
 
    }//GEN-LAST:event_jMenuItem4ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        boolean tahmindurumu=false;
        String tahminEdilenKelime = jTextField3.getText().trim().toUpperCase();

        if (tahminEdilenKelime.isEmpty()) {
         JOptionPane.showMessageDialog(this, "kelime yazılmamış");
            return;
        }

  
        int kelimedekiler = jPanel6.getComponentCount();
        String kelimeninkendisi = "";

        for (int i = 0; i < kelimedekiler; i++) {
            JLabel siradakiLabel = (JLabel) jPanel6.getComponent(i);
            String kelimedekiharf = siradakiLabel.getName();
            if (kelimedekiharf != null) {
                kelimeninkendisi+= kelimedekiharf; 
            }
        }

 
        if (tahminEdilenKelime.equals(kelimeninkendisi)) {
            tahmindurumu = true;

    
            for (int i = 0; i < kelimedekiler; i++) {
                JLabel siradakiLabel = (JLabel) jPanel6.getComponent(i);
                siradakiLabel.setText(siradakiLabel.getName());
            }
            timer.stop();
            JOptionPane.showMessageDialog(this,"tebrikler kazandınız");
          
            oyundurumu("kazandınız");

            return;
        }
        if (!tahmindurumu) {
            sayac++;

            pngler.putClientProperty("iconName", "C:\\p2Oyun\\Resimler\\" + sayac + ".jpg");
            String dosyaisim = (String) pngler.getClientProperty("iconName");

            try {
              File dosya = new File(dosyaisim);
                if (dosya.exists()) {

                    pngler.setIcon(new ImageIcon(dosyaisim));
                } else {
                    System.out.println("dosya bulunamadı");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        if (sayac == 11) {
            jPanel6.revalidate();
            jPanel6.repaint();
            timer.stop();
           JOptionPane.showMessageDialog(this, "oyun bitti kaybettiniz.oyunu yeniden başlatıp yeniden deneyebilirsiniz");
            oyundurumu("kaybettiniz");
         
        }

        jPanel6.revalidate();
        jPanel6.repaint();
        jTextField3.setText("");
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        boolean tahmindurumu=false;
        String tahminEdilenHarf = jTextField2.getText().trim().toUpperCase();

        if (tahminEdilenHarf.isEmpty()) {
  JOptionPane.showMessageDialog(this, "harf yazılmamış");
            return;
        }

        int kelimedekiler = jPanel6.getComponentCount();
        for (int i = 0; i <kelimedekiler; i++) {

            JLabel siradakiLabel = (JLabel) jPanel6.getComponent(i);

            String kelimedekiharf = siradakiLabel.getName();

            if (kelimedekiharf != null&&kelimedekiharf.equals(tahminEdilenHarf)) {
                siradakiLabel.setText(tahminEdilenHarf);
                tahmindurumu=true;

            }}
           
            boolean hepsiAcildiMi = true;
            for (int i = 0; i < kelimedekiler; i++) {
                JLabel lbl = (JLabel) jPanel6.getComponent(i);
                if (lbl.getText().equals("*")) {
                    hepsiAcildiMi = false;
                    break;
                }
            }

            
            if (hepsiAcildiMi) {
                if (timer != null) {
                    timer.stop();
                }
                oyundurumu("KAZANDINIZ");
                return;
            }

            if (!tahmindurumu) {
                sayac++;

                pngler.putClientProperty("iconName", "C:\\p2Oyun\\Resimler\\" + sayac + ".jpg");
                String dosyaisim = (String) pngler.getClientProperty("iconName");

                try {
                 File dosya = new File(dosyaisim);
                    if (dosya.exists()) {

                        pngler.setIcon(new ImageIcon(dosyaisim));
                    } else {
                        System.out.println("dosya bulunamadı");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            if (sayac == 11) {
                jPanel6.revalidate();
                jPanel6.repaint();
                timer.stop();
               JOptionPane.showMessageDialog(this, "oyun bitti kaybettiniz.oyuna yeniden başlayıp tekrar deneyebilirsiniz");
                oyundurumu("kaybettiniz");
            
            }
            jPanel6.revalidate();
            jPanel6.repaint();
            jTextField2.setText("");
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jTextField2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField2ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:

   File dosya = new File("C:\\p2Oyun\\TXTDosyalar\\sifre.txt");
        String girilenSifre = jTextField1.getText();

        if (girilenSifre.equals("")) {
          JOptionPane.showMessageDialog(this, "şifrenizi giriniz");
            return;
        }

        if (!dosya.exists()) {
            try {
             PrintWriter yazici = new PrintWriter(dosya);
                yazici.println(girilenSifre);
                yazici.close();

              JOptionPane.showMessageDialog(this, "şifreniz başarıyla kaydedildi");
                jTextField1.setText("");
                logetiketi("yeni şifre belirlendi");
            } catch (Exception hata) {
              JOptionPane.showMessageDialog(this, "Dosya oluşturulamadı.hata");
            }
        }

        else {

            String kayitliSifre = "";
            try {
             Scanner okuyucu = new Scanner(dosya);
                kayitliSifre = okuyucu.next();
                okuyucu.close();
            } catch (Exception hata) {
                hata.printStackTrace();
            }

            if (girilenSifre.equals(kayitliSifre)) {
             JOptionPane.showMessageDialog(this, "giriş başarılı. oyun başlıyor");
                logetiketi("şifre doğru girildi");

                jTabbedPane1.setEnabledAt(1, true);
                jTabbedPane1.setSelectedIndex(1);
                jTabbedPane1.setEnabledAt(0, false);
                kronometre = 0;
                duraklat = false;
                
                timer.start();

                String secilenKelime = "";
            ArrayList<String> kelimeler = new ArrayList<>();

                try (BufferedReader br = new BufferedReader(new FileReader("C:\\p2Oyun\\TXTDosyalar\\kelimeler.txt"))) {
                    String satir;
                    while ((satir = br.readLine()) != null) {
                        if (!satir.trim().isEmpty()) {
                            kelimeler.add(satir.trim().toUpperCase(Locale.forLanguageTag("TR")));
                        }
                    }
                } catch (IOException ex) {
                    System.out.println("kelimeler.txt bulunamadı, yedek kelime yükleniyor.");
                }

                if (!kelimeler.isEmpty()) {
                    secilenKelime = kelimeler.get(new Random().nextInt(kelimeler.size()));
                } else {
                    secilenKelime = "bilgisayar";
                }

                jPanel6.removeAll();
                jPanel6.setLayout(new FlowLayout( FlowLayout.CENTER, 15, 20));

                for (int i = 0; i < secilenKelime.length(); i++) {
                    JLabel lblHarf = new JLabel("*");
                    lblHarf.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 26));

                    lblHarf.setName(String.valueOf(secilenKelime.charAt(i)));

                    jPanel6.add(lblHarf);
                }

                jPanel6.revalidate();
                jPanel6.repaint();

            } else {
               JOptionPane.showMessageDialog(this, "şifre hatalı.tekrar deneyiniz");
                logetiketi("şifre yanlış girildi");
                jTextField1.setText("");
                adet++;
                if(adet==3){
                   JOptionPane.showMessageDialog(this,"deneme hakkınız bitmiştir.program kapanıyor");
                    System.exit(0);
                }else{

                }

                    }
                     }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
                                          
   File dosya = new File("C:\\p2Oyun\\TXTDosyalar\\sifre.txt");
    String girilenSifre = txtSkor.getText();

    if (girilenSifre.equals("")) {
       JOptionPane.showMessageDialog(this, "Şifrenizi giriniz");
        return;
    }

    String kayitliSifre = "";
    try {
        if (dosya.exists()) {
        Scanner okuyucu = new Scanner(dosya);
            kayitliSifre = okuyucu.next();
            okuyucu.close();
        }
    } catch (Exception e) {
        e.printStackTrace();
    }

    if (girilenSifre.equals(kayitliSifre)) {
      File skorDosyasi = new File("C:\\p2Oyun\\TXTDosyalar\\oyunlar.txt");
        try {
         
           FileWriter fw = new FileWriter(skorDosyasi, false);
            fw.write("");
            fw.close();

          JOptionPane.showMessageDialog(this, "eski skorlar silindi");
            logetiketi("Buton Kullanıldı: Eski skor listesi temizlendi.");
            
            txtSkor.setText("");
            skorlariTabloyaYukle();  
        } catch (Exception e) {
            e.printStackTrace();
        }
    } else {
     JOptionPane.showMessageDialog(this, "Şifre hatalı.işlem başarısız");
        logetiketi("Hatalı Giriş Denemesi: Skorları temizleme işlemi başarısız.");
        txtSkor.setText("");
    }

    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
        File dosya = new File("C:\\p2Oyun\\TXTDosyalar\\sifre.txt");
    String girilenSifre = txtlog.getText();

    if (girilenSifre.equals("")) {
       JOptionPane.showMessageDialog(this, "Şifrenizi giriniz");
        return;
    }

    String kayitliSifre = "";
    try {
        if (dosya.exists()) {
            Scanner okuyucu = new java.util.Scanner(dosya);
            kayitliSifre = okuyucu.next();
            okuyucu.close();
        }
    } catch (Exception hata) {
        hata.printStackTrace();
    }

    if (girilenSifre.equals(kayitliSifre)) {
      File logDosyasi = new File("C:\\p2Oyun\\TXTDosyalar\\log.txt");
        try {
         FileWriter fw = new FileWriter(logDosyasi, false);
            fw.write("");
            fw.close();

         JOptionPane.showMessageDialog(this, "Tüm sistem logları başarıyla temizlendi!");
            
            
            logetiketi("Buton Kullanıldı: Sistem log listesi temizlendi.");
            
            txtlog.setText("");
            loglariTabloyaYukle();  
        } catch (Exception e) {
           e.printStackTrace();
        }
    } else {
       JOptionPane.showMessageDialog(this, "Şifre hatalı. Yetkiniz yok!");
        logetiketi("Hatalı Giriş Denemesi: Logları temizleme işlemi başarısız.");
        txtlog.setText("");
    }
    }//GEN-LAST:event_jButton5ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new oyun_ekrani().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItem2;
    private javax.swing.JMenuItem jMenuItem3;
    private javax.swing.JMenuItem jMenuItem4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTable jTable3;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JLabel pngler;
    private javax.swing.JTextField txtSkor;
    private javax.swing.JTextField txtlog;
    // End of variables declaration//GEN-END:variables
}