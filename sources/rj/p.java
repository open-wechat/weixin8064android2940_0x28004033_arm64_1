package rj;

/* loaded from: classes11.dex */
public abstract class p {
    public static byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[256];
        for (int i16 = 0; i16 < 256; i16++) {
            bArr3[i16] = (byte) i16;
        }
        if (bArr2 == null || bArr2.length == 0) {
            bArr3 = null;
        } else {
            int length = 0;
            int i17 = 0;
            for (int i18 = 0; i18 < 256; i18++) {
                int i19 = bArr2[length] & 255;
                byte b16 = bArr3[i18];
                i17 = (i19 + (b16 & 255) + i17) & 255;
                bArr3[i18] = bArr3[i17];
                bArr3[i17] = b16;
                length = (length + 1) % bArr2.length;
            }
        }
        byte[] bArr4 = new byte[bArr.length];
        int i26 = 0;
        int i27 = 0;
        for (int i28 = 0; i28 < bArr.length; i28++) {
            i26 = (i26 + 1) & 255;
            byte b17 = bArr3[i26];
            i27 = ((b17 & 255) + i27) & 255;
            bArr3[i26] = bArr3[i27];
            bArr3[i27] = b17;
            bArr4[i28] = (byte) (bArr3[((bArr3[i26] & 255) + (b17 & 255)) & 255] ^ bArr[i28]);
        }
        return bArr4;
    }

    public static byte[] b(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            return null;
        }
        return a(bArr, bArr2);
    }

    public static byte[] c(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            return null;
        }
        return a(bArr, bArr2);
    }
}
