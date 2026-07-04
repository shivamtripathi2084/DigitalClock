import javax.swing.*;

import java.awt.Color;
import java.awt.Font;
import java.text.SimpleDateFormat;
import java.util.Calendar;

public class DigitalClock extends JFrame {

    JLabel l1, l2;
    SimpleDateFormat sd, sd1;

    DigitalClock(String s) {
        super(s);
    }

    DigitalClock() {
    }

    void setComponents() {
        l1 = new JLabel();
        l2 = new JLabel();

        l1.setFont(new Font("Verdana", Font.BOLD,40));
        Color c1 = Color.RED;
        Color c2 = c1.brighter();
        l1.setForeground(c2);
        l1.setBackground(Color.BLACK);
        l1.setOpaque(true);
        setLayout(null);
        add(l1);
        l1.setBounds(50, 50, 350, 50);

        l2.setFont(new Font("Verdana", Font.BOLD,40));
        l2.setForeground(c2);
        l2.setBackground(Color.BLACK);
        l2.setOpaque(true);
        add(l2);
        l2.setBounds(50, 120, 350, 50);

        sd = new SimpleDateFormat("hh:mm:ss a");
        sd1 = new SimpleDateFormat("dd:MM:yyyy");

        String time = sd.format(Calendar.getInstance().getTime());
        l1.setText(time);


        String day = sd1.format(Calendar.getInstance().getTime());
        l2.setText(day);
        while (true) {
            time = sd.format(Calendar.getInstance().getTime());
            l1.setText(time);

            try{
                Thread.sleep(1000);
            }catch(Exception e){

            }
        }
    
    }



    public static void main(String[] args) {

        DigitalClock d1 = new DigitalClock("Digital Clocck");

        d1.setVisible(true);
        d1.setSize(500, 500);
        d1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        d1.setComponents();

    }
}