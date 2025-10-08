package rj;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes7.dex */
public abstract class m {
    public static int a(byte[] bArr, int i16, int i17, int i18) {
        int i19 = i16 ^ i18;
        int i26 = i18 >> 2;
        for (int i27 = 0; i27 < i26; i27++) {
            int i28 = (i27 << 2) + i17;
            int i29 = ((bArr[i28 + 0] & 255) | (((((bArr[i28 + 3] << 8) | (bArr[i28 + 2] & 255)) << 8) | (bArr[i28 + 1] & 255)) << 8)) * 1540483477;
            i19 = (i19 * 1540483477) ^ ((i29 ^ (i29 >>> 24)) * 1540483477);
        }
        int i36 = i18 - (i26 << 2);
        if (i36 != 0) {
            if (i36 >= 3) {
                i19 ^= bArr[(i17 + i18) - 3] << 16;
            }
            if (i36 >= 2) {
                i19 ^= bArr[(i17 + i18) - 2] << 8;
            }
            if (i36 >= 1) {
                i19 ^= bArr[(i17 + i18) - 1];
            }
            i19 *= 1540483477;
        }
        int i37 = ((i19 >>> 13) ^ i19) * 1540483477;
        return i37 ^ (i37 >>> 15);
    }

    public static int b(int i16, int i17) {
        if (i17 < 0 || i17 >= Integer.MAX_VALUE) {
            return 0;
        }
        byte[] bArr = new byte[4];
        for (int i18 = 0; i18 < 4; i18++) {
            bArr[i18] = (byte) ((i16 >> (i18 * 8)) & 255);
        }
        return (int) ((a(bArr, 0, 0, 4) & KeyboardMap.kValueMask) % i17);
    }
}
