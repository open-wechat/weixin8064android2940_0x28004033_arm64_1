package f4;

/* loaded from: classes11.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f225783a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static char[] f225784b = new char[24];

    public static int a(int i16, int i17, boolean z16, int i18) {
        if (i16 > 99 || (z16 && i18 >= 3)) {
            return i17 + 3;
        }
        if (i16 > 9 || (z16 && i18 >= 2)) {
            return i17 + 2;
        }
        if (z16 || i16 > 0) {
            return i17 + 1;
        }
        return 0;
    }

    public static int b(long j16, int i16) {
        char c16;
        int i17;
        int i18;
        int i19;
        int i26;
        int i27;
        long j17 = j16;
        if (f225784b.length < i16) {
            f225784b = new char[i16];
        }
        char[] cArr = f225784b;
        if (j17 == 0) {
            int i28 = i16 - 1;
            while (i28 > 0) {
                cArr[0] = ' ';
            }
            cArr[0] = '0';
            return 1;
        }
        if (j17 > 0) {
            c16 = '+';
        } else {
            j17 = -j17;
            c16 = '-';
        }
        int i29 = (int) (j17 % 1000);
        int iFloor = (int) Math.floor(j17 / 1000);
        if (iFloor > 86400) {
            i17 = iFloor / 86400;
            iFloor -= 86400 * i17;
        } else {
            i17 = 0;
        }
        if (iFloor > 3600) {
            i18 = iFloor / 3600;
            iFloor -= i18 * 3600;
        } else {
            i18 = 0;
        }
        if (iFloor > 60) {
            int i36 = iFloor / 60;
            i19 = iFloor - (i36 * 60);
            i26 = i36;
        } else {
            i19 = iFloor;
            i26 = 0;
        }
        if (i16 != 0) {
            int iA = a(i17, 1, false, 0);
            int iA2 = iA + a(i18, 1, iA > 0, 2);
            int iA3 = iA2 + a(i26, 1, iA2 > 0, 2);
            int iA4 = iA3 + a(i19, 1, iA3 > 0, 2);
            i27 = 0;
            for (int iA5 = iA4 + a(i29, 2, true, iA4 > 0 ? 3 : 0) + 1; iA5 < i16; iA5++) {
                cArr[i27] = ' ';
                i27++;
            }
        } else {
            i27 = 0;
        }
        cArr[i27] = c16;
        int i37 = i27 + 1;
        boolean z16 = i16 != 0;
        int iC = c(cArr, i17, 'd', i37, false, 0);
        int iC2 = c(cArr, i18, 'h', iC, iC != i37, z16 ? 2 : 0);
        int iC3 = c(cArr, i26, 'm', iC2, iC2 != i37, z16 ? 2 : 0);
        int iC4 = c(cArr, i19, 's', iC3, iC3 != i37, z16 ? 2 : 0);
        int iC5 = c(cArr, i29, 'm', iC4, true, (!z16 || iC4 == i37) ? 0 : 3);
        cArr[iC5] = 's';
        return iC5 + 1;
    }

    public static int c(char[] cArr, int i16, char c16, int i17, boolean z16, int i18) {
        int i19;
        if (!z16 && i16 <= 0) {
            return i17;
        }
        if ((!z16 || i18 < 3) && i16 <= 99) {
            i19 = i17;
        } else {
            int i26 = i16 / 100;
            cArr[i17] = (char) (i26 + 48);
            i19 = i17 + 1;
            i16 -= i26 * 100;
        }
        if ((z16 && i18 >= 2) || i16 > 9 || i17 != i19) {
            int i27 = i16 / 10;
            cArr[i19] = (char) (i27 + 48);
            i19++;
            i16 -= i27 * 10;
        }
        cArr[i19] = (char) (i16 + 48);
        int i28 = i19 + 1;
        cArr[i28] = c16;
        return i28 + 1;
    }
}
