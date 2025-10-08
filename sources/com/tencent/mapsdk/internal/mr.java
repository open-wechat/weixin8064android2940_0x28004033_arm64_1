package com.tencent.mapsdk.internal;

import java.io.InputStream;

/* loaded from: classes8.dex */
public final class mr implements mu {
    private static byte a(InputStream inputStream) {
        return (byte) inputStream.read();
    }

    private static boolean b(InputStream inputStream) {
        return ((byte) inputStream.read()) != 0;
    }

    private static int c(InputStream inputStream) {
        return (int) a(2, inputStream);
    }

    private static char d(InputStream inputStream) {
        long j16 = 0;
        for (int i16 = 0; i16 < 2; i16++) {
            j16 |= (((byte) inputStream.read()) & 255) << (i16 * 8);
        }
        return (char) j16;
    }

    private static int e(InputStream inputStream) {
        return (int) a(4, inputStream);
    }

    private static long f(InputStream inputStream) {
        return a(8, inputStream);
    }

    private static String g(InputStream inputStream) {
        int iA = (int) a(2, inputStream);
        byte[] bArr = new byte[iA];
        int i16 = 0;
        while (i16 < iA) {
            i16 += inputStream.read(bArr, i16, iA - i16);
        }
        return new String(bArr);
    }

    private static byte[] a(InputStream inputStream, int i16) {
        byte[] bArr = new byte[i16];
        int i17 = 0;
        while (i17 < i16) {
            i17 += inputStream.read(bArr, i17, i16 - i17);
        }
        return bArr;
    }

    private static long a(int i16, InputStream inputStream) {
        long j16 = 0;
        for (int i17 = i16 - 1; i17 >= 0; i17--) {
            j16 |= (((byte) inputStream.read()) & 255) << (i17 * 8);
        }
        return j16;
    }
}
