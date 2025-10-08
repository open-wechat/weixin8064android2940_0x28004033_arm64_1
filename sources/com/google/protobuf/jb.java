package com.google.protobuf;

/* loaded from: classes14.dex */
public abstract class jb {
    public static void a(byte b16, byte b17, byte b18, byte b19, char[] cArr, int i16) throws y6 {
        if (d(b17) || (((b16 << 28) + (b17 + 112)) >> 30) != 0 || d(b18) || d(b19)) {
            throw y6.c();
        }
        int i17 = ((b16 & 7) << 18) | ((b17 & 63) << 12) | ((b18 & 63) << 6) | (b19 & 63);
        cArr[i16] = (char) ((i17 >>> 10) + 55232);
        cArr[i16 + 1] = (char) ((i17 & 1023) + 56320);
    }

    public static void b(byte b16, byte b17, char[] cArr, int i16) throws y6 {
        if (b16 < -62 || d(b17)) {
            throw y6.c();
        }
        cArr[i16] = (char) (((b16 & 31) << 6) | (b17 & 63));
    }

    public static void c(byte b16, byte b17, byte b18, char[] cArr, int i16) throws y6 {
        if (d(b17) || ((b16 == -32 && b17 < -96) || ((b16 == -19 && b17 >= -96) || d(b18)))) {
            throw y6.c();
        }
        cArr[i16] = (char) (((b16 & 15) << 12) | ((b17 & 63) << 6) | (b18 & 63));
    }

    public static boolean d(byte b16) {
        return b16 > -65;
    }
}
