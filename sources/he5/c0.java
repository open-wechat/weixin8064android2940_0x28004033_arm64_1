package he5;

/* loaded from: classes15.dex */
public abstract class c0 {
    public static int a(je5.a aVar, int i16) {
        int i17 = 0;
        for (int i18 = i16; i18 >= 0; i18--) {
            i17 = (i17 >>> 8) | ((aVar.readByte() & 255) << 24);
        }
        return i17 >> ((3 - i16) * 8);
    }

    public static int b(je5.a aVar, int i16, boolean z16) {
        int i17 = 0;
        if (z16) {
            while (i16 >= 0) {
                i17 = ((aVar.readByte() & 255) << 24) | (i17 >>> 8);
                i16--;
            }
            return i17;
        }
        for (int i18 = i16; i18 >= 0; i18--) {
            i17 = (i17 >>> 8) | ((aVar.readByte() & 255) << 24);
        }
        return i17 >>> ((3 - i16) * 8);
    }

    public static void c(je5.b bVar, int i16, long j16) {
        int iNumberOfTrailingZeros = 64 - Long.numberOfTrailingZeros(j16);
        if (iNumberOfTrailingZeros == 0) {
            iNumberOfTrailingZeros = 1;
        }
        int i17 = (iNumberOfTrailingZeros + 7) >> 3;
        long j17 = j16 >> (64 - (i17 * 8));
        bVar.e(i16 | ((i17 - 1) << 5));
        while (i17 > 0) {
            bVar.e((byte) j17);
            j17 >>= 8;
            i17--;
        }
    }

    public static void d(je5.b bVar, int i16, long j16) {
        int iNumberOfLeadingZeros = ((65 - Long.numberOfLeadingZeros((j16 >> 63) ^ j16)) + 7) >> 3;
        bVar.e(i16 | ((iNumberOfLeadingZeros - 1) << 5));
        while (iNumberOfLeadingZeros > 0) {
            bVar.e((byte) j16);
            j16 >>= 8;
            iNumberOfLeadingZeros--;
        }
    }

    public static void e(je5.b bVar, int i16, long j16) {
        int iNumberOfLeadingZeros = 64 - Long.numberOfLeadingZeros(j16);
        if (iNumberOfLeadingZeros == 0) {
            iNumberOfLeadingZeros = 1;
        }
        int i17 = (iNumberOfLeadingZeros + 7) >> 3;
        bVar.e(i16 | ((i17 - 1) << 5));
        while (i17 > 0) {
            bVar.e((byte) j16);
            j16 >>= 8;
            i17--;
        }
    }
}
