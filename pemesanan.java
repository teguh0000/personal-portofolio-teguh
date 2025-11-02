import java.util.Scanner;

public class pemesanan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Menu[] menuMakanan = {
            new Menu("Nasi Goreng", 15000, "Makanan"),
            new Menu("Mie Ayam", 12000, "Makanan"),
            new Menu("Sate Ayam", 20000, "Makanan"),
            new Menu("Ayam Bakar", 25000, "Makanan")
        };
        Menu[] menuMinuman = {
            new Menu("Es Teh", 5000, "Minuman"),
            new Menu("Jus Alpukat", 10000, "Minuman"),
            new Menu("Kopi", 8000, "Minuman"),
            new Menu("Susu Coklat", 12000, "Minuman")
        };
        System.out.println("=== Menu Makanan ===");
        System.out.println("1. " + menuMakanan[0].nama + " - Rp " + menuMakanan[0].harga);
        System.out.println("2. " + menuMakanan[1].nama + " - Rp " + menuMakanan[1].harga);
        System.out.println("3. " + menuMakanan[2].nama + " - Rp " + menuMakanan[2].harga);
        System.out.println("4. " + menuMakanan[3].nama + " - Rp " + menuMakanan[3].harga);

        System.out.println("=== Menu Minuman ===");
        System.out.println("1. " + menuMinuman[0].nama + " - Rp " + menuMinuman[0].harga);
        System.out.println("2. " + menuMinuman[1].nama + " - Rp " + menuMinuman[1].harga);
        System.out.println("3. " + menuMinuman[2].nama + " - Rp " + menuMinuman[2].harga);
        System.out.println("4. " + menuMinuman[3].nama + " - Rp " + menuMinuman[3].harga);


        System.out.println("\nMasukan pesanan anda (maksimal 4 menu):");
        System.out.print("menu 1: ");
        String pesanan1 = input.nextLine();
        System.out.print("jumlah: ");
        int jumlah1 = input.nextInt();
        input.nextLine();

        System.out.print("Apakah anda ingin memesan yang lain? (y/t): ");
        String tambah = input.nextLine();

        String pesanan2 = "";
        int jumlah2 = 0;
        if(tambah.equalsIgnoreCase("y")) {
            System.out.print("menu 2: ");
            pesanan2 = input.nextLine();
            System.out.print("jumlah: ");
            jumlah2 = input.nextInt();
            input.nextLine();
        }   

        double total = 0;
        double harga1 = cariHarga(menuMakanan, menuMinuman, pesanan1);
        if (harga1 > 0) total += harga1 * jumlah1;

        double harga2 = 0;
        if (!pesanan2.equals("")){
            harga2 = cariHarga(menuMakanan, menuMinuman, pesanan2);
            if (harga2 > 0) total += harga2 * jumlah2;
        }
        
        double pajak = total * 0.10;
        double pelayanan = 20000;
        double totalSetelahPajak = total + pajak + pelayanan;

        double diskon = 0;
        boolean dapatGratisMinuman = false;
        
        if (total > 100000) {
            diskon = totalSetelahPajak * 0.10; // diskon 10%
        } else if (total > 50000) {
            dapatGratisMinuman = true;
        }  
        double totalAkhir = totalSetelahPajak - diskon; 
        
        System.out.println("\n=== STRUK PEMBAYARAN ===");
        System.out.println("pesanan 1: " + pesanan1 + " x" + jumlah1 + " = Rp " + (harga1 * jumlah1));
        if (!pesanan2.equals("")) {
            System.out.println("pesanan 2: " + pesanan2 + " x" + jumlah2 + " = Rp " + (harga2 * jumlah2));
        }
        System.out.println("-----------------------------");
        System.out.println("Total: Rp " + total);
        System.out.println("Pajak (10%): Rp " + pajak);
        System.out.println("Biaya Pelayanan: Rp " + pelayanan);
        if (diskon > 0) {
            System.out.println("Diskon(10%)  : -Rp " + diskon);
        } else if (dapatGratisMinuman) {
            System.out.println("promo : BELI 1 GRATIS 1 untuk minuman termurah");
        }
        System.out.println("-----------------------------");
        System.out.println("total akhir: Rp " + totalAkhir);
        System.out.println("=============================");
        System.out.println("Terima kasih atas kunjungan anda!");
        
        input.close();
    }

    public static double cariHarga(Menu[] menuMakanan, Menu[] menuMinuman, String namaMenu) {
        if (namaMenu.equalsIgnoreCase(menuMakanan[0].nama)) return menuMakanan[0].harga;
        else if (namaMenu.equalsIgnoreCase(menuMakanan[1].nama)) return menuMakanan[1].harga;
        else if (namaMenu.equalsIgnoreCase(menuMakanan[2].nama)) return menuMakanan[2].harga;
        else if (namaMenu.equalsIgnoreCase(menuMakanan[3].nama)) return menuMakanan[3].harga;
        else if (namaMenu.equalsIgnoreCase(menuMinuman[0].nama)) return menuMinuman[0].harga;
        else if (namaMenu.equalsIgnoreCase(menuMinuman[1].nama)) return menuMinuman[1].harga;
        else if (namaMenu.equalsIgnoreCase(menuMinuman[2].nama)) return menuMinuman[2].harga;
        else if (namaMenu.equalsIgnoreCase(menuMinuman[3].nama)) return menuMinuman[3].harga;
        else return 0;
    }
}
