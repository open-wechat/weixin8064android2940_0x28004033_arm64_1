package wk5;

/* loaded from: classes10.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f393273a;

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f393274b;

    static {
        int[] iArr = new int[256];
        int i16 = 0;
        for (int i17 = 0; i17 < 256; i17++) {
            iArr[i17] = "0123456789abcdef".charAt(i17 & 15) | ("0123456789abcdef".charAt(i17 >> 4) << '\b');
        }
        f393273a = iArr;
        int[] iArr2 = new int[256];
        for (int i18 = 0; i18 < 256; i18++) {
            iArr2[i18] = "0123456789ABCDEF".charAt(i18 & 15) | ("0123456789ABCDEF".charAt(i18 >> 4) << '\b');
        }
        f393274b = iArr2;
        int[] iArr3 = new int[256];
        for (int i19 = 0; i19 < 256; i19++) {
            iArr3[i19] = -1;
        }
        int i26 = 0;
        int i27 = 0;
        while (i26 < "0123456789abcdef".length()) {
            iArr3["0123456789abcdef".charAt(i26)] = i27;
            i26++;
            i27++;
        }
        int i28 = 0;
        int i29 = 0;
        while (i28 < "0123456789ABCDEF".length()) {
            iArr3["0123456789ABCDEF".charAt(i28)] = i29;
            i28++;
            i29++;
        }
        long[] jArr = new long[256];
        for (int i36 = 0; i36 < 256; i36++) {
            jArr[i36] = -1;
        }
        int i37 = 0;
        int i38 = 0;
        while (i37 < "0123456789abcdef".length()) {
            jArr["0123456789abcdef".charAt(i37)] = i38;
            i37++;
            i38++;
        }
        int i39 = 0;
        while (i16 < "0123456789ABCDEF".length()) {
            jArr["0123456789ABCDEF".charAt(i16)] = i39;
            i16++;
            i39++;
        }
    }

    public static final int a(long j16) {
        boolean z16 = false;
        if (0 <= j16 && j16 <= 2147483647L) {
            z16 = true;
        }
        if (z16) {
            return (int) j16;
        }
        throw new IllegalArgumentException("The resulting string length is too big: " + ((Object) oh5.x.a(j16)));
    }

    public static final int b(byte[] bArr, int i16, int[] iArr, char[] cArr, int i17) {
        int i18 = iArr[bArr[i16] & 255];
        cArr[i17] = (char) (i18 >> 8);
        cArr[i17 + 1] = (char) (i18 & 255);
        return i17 + 2;
    }

    public static final int c(String str, char[] cArr, int i16) {
        int length = str.length();
        if (length != 0) {
            if (length != 1) {
                str.getChars(0, str.length(), cArr, i16);
            } else {
                cArr[i16] = str.charAt(0);
            }
        }
        return i16 + str.length();
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x016f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String d(byte[] r20, wk5.i r21, int r22, java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wk5.f.d(byte[], wk5.i, int, java.lang.Object):java.lang.String");
    }
}
