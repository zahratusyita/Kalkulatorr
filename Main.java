package week3.Kalkulatorr;

public class Main {
    public static void main(String[] args) {
        Kalkulator k = new Kalkulator();

        int hasilTambah = k.tambah(2, 3);
        int hasilKali = k.kali(4, 6);

        System.out.println("2 + 3 = " + hasilTambah);
        System.out.println("4 * 6 = " + hasilKali);
    }
}
