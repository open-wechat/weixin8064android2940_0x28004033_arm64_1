package uj5;

import com.tencent.wxmm.v2encoder;

/* loaded from: classes11.dex */
public abstract class b1 {
    public static int a(byte[] bArr, int i16, int i17) {
        byte b16 = bArr[i16 - 1];
        int i18 = i17 - i16;
        if (i18 == 0) {
            if (b16 > -12) {
                return -1;
            }
            return b16;
        }
        if (i18 == 1) {
            byte b17 = bArr[i16];
            if (b16 > -12 || b17 > -65) {
                return -1;
            }
            return b16 ^ (b17 << 8);
        }
        if (i18 != 2) {
            throw new AssertionError();
        }
        byte b18 = bArr[i16];
        byte b19 = bArr[i16 + 1];
        if (b16 > -12 || b18 > -65 || b19 > -65) {
            return -1;
        }
        return ((b18 << 8) ^ b16) ^ (b19 << v2encoder.enumCODEC_vcodec2);
    }

    public static int b(byte[] bArr, int i16, int i17) {
        while (i16 < i17 && bArr[i16] >= 0) {
            i16++;
        }
        if (i16 >= i17) {
            return 0;
        }
        while (i16 < i17) {
            int i18 = i16 + 1;
            byte b16 = bArr[i16];
            if (b16 < 0) {
                if (b16 < -32) {
                    if (i18 >= i17) {
                        return b16;
                    }
                    if (b16 >= -62) {
                        i16 = i18 + 1;
                        if (bArr[i18] > -65) {
                        }
                    }
                    return -1;
                }
                if (b16 < -16) {
                    if (i18 >= i17 - 1) {
                        return a(bArr, i18, i17);
                    }
                    int i19 = i18 + 1;
                    byte b17 = bArr[i18];
                    if (b17 <= -65 && ((b16 != -32 || b17 >= -96) && (b16 != -19 || b17 < -96))) {
                        i16 = i19 + 1;
                        if (bArr[i19] > -65) {
                        }
                    }
                } else {
                    if (i18 >= i17 - 2) {
                        return a(bArr, i18, i17);
                    }
                    int i26 = i18 + 1;
                    byte b18 = bArr[i18];
                    if (b18 <= -65 && (((b16 << 28) + (b18 + 112)) >> 30) == 0) {
                        int i27 = i26 + 1;
                        if (bArr[i26] <= -65) {
                            i18 = i27 + 1;
                            if (bArr[i27] > -65) {
                            }
                        }
                    }
                }
                return -1;
            }
            i16 = i18;
        }
        return 0;
    }
}
