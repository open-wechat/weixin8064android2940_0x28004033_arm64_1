package le5;

/* loaded from: classes14.dex */
public abstract class a {
    public static String a(int i16) {
        char[] cArr = new char[9];
        if (i16 < 0) {
            cArr[0] = '-';
            i16 = -i16;
        } else {
            cArr[0] = '+';
        }
        for (int i17 = 0; i17 < 8; i17++) {
            cArr[8 - i17] = Character.forDigit(i16 & 15, 16);
            i16 >>= 4;
        }
        return new String(cArr);
    }

    public static String b(int i16) {
        char[] cArr = new char[4];
        for (int i17 = 0; i17 < 4; i17++) {
            cArr[3 - i17] = Character.forDigit(i16 & 15, 16);
            i16 >>= 4;
        }
        return new String(cArr);
    }

    public static String c(int i16) {
        return i16 == ((char) i16) ? b(i16) : d(i16);
    }

    public static String d(int i16) {
        char[] cArr = new char[8];
        for (int i17 = 0; i17 < 8; i17++) {
            cArr[7 - i17] = Character.forDigit(i16 & 15, 16);
            i16 >>= 4;
        }
        return new String(cArr);
    }

    public static String e(long j16) {
        char[] cArr = new char[16];
        for (int i16 = 0; i16 < 16; i16++) {
            cArr[15 - i16] = Character.forDigit(((int) j16) & 15, 16);
            j16 >>= 4;
        }
        return new String(cArr);
    }
}
