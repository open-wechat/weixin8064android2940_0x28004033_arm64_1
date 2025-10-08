package com.tencent.mapsdk.internal;

import com.tencent.wxmm.v2encoder;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* loaded from: classes11.dex */
public final class mt implements mu {

    /* renamed from: g, reason: collision with root package name */
    private static final String f31887g = "UTF-16LE";

    /* renamed from: h, reason: collision with root package name */
    private ByteArrayOutputStream f31888h = new ByteArrayOutputStream();

    private void a(byte b16) {
        this.f31888h.write(b16);
    }

    private static byte[] b(long j16) {
        return new byte[]{(byte) j16, (byte) (j16 >> 8), (byte) (j16 >> 16), (byte) (j16 >> 24), (byte) (j16 >> 32), (byte) (j16 >> 40), (byte) (j16 >> 48), (byte) (j16 >> 56)};
    }

    private void c(byte[] bArr) {
        this.f31888h.write(bArr, 0, bArr.length);
    }

    private static byte[] d(int i16) {
        return new byte[]{(byte) i16, (byte) (i16 >> 8), (byte) (i16 >> 16), (byte) (i16 >> 24)};
    }

    private static long e(byte[] bArr) {
        return (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16) | ((bArr[3] & 255) << 24) | ((bArr[4] & 255) << 32) | ((bArr[5] & 255) << 40) | ((bArr[6] & 255) << 48) | ((bArr[7] & 255) << 56);
    }

    private static float f(byte[] bArr) {
        return Float.intBitsToFloat(a(bArr));
    }

    private static double g(byte[] bArr) {
        return Double.longBitsToDouble((bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16) | ((bArr[3] & 255) << 24) | ((bArr[4] & 255) << 32) | ((bArr[5] & 255) << 40) | ((bArr[6] & 255) << 48) | ((bArr[7] & 255) << 56));
    }

    private void a(boolean z16) {
        a(z16 ? (byte) 1 : (byte) 0);
    }

    private static byte[] b(String str) {
        if (str != null) {
            try {
                return str.getBytes(f31887g);
            } catch (Exception unused) {
            }
        }
        return new byte[0];
    }

    private void c(int i16) {
        a(i16, 4);
    }

    private static boolean d(byte[] bArr) {
        return bArr[0] > 0;
    }

    private void a(int i16) {
        a(i16, 2);
    }

    public static String b(byte[] bArr) {
        try {
            return new String(bArr, f31887g).trim();
        } catch (Exception unused) {
            return null;
        }
    }

    private void a(char c16) {
        for (int i16 = 0; i16 < 2; i16++) {
            a((byte) ((c16 >> (i16 * 8)) & 255));
        }
    }

    private static byte[] b(int i16) {
        byte[] bArr = new byte[4];
        long j16 = i16;
        for (int i17 = 3; i17 >= 0; i17--) {
            bArr[(4 - i17) - 1] = (byte) ((j16 >> (i17 * 8)) & 255);
        }
        return bArr;
    }

    private static void a(long j16, byte[] bArr) {
        for (int i16 = 3; i16 >= 0; i16--) {
            bArr[(4 - i16) - 1] = (byte) ((j16 >> (i16 * 8)) & 255);
        }
    }

    private void a(long j16) {
        a(j16, 8);
    }

    private void a(String str) {
        if (str == null) {
            return;
        }
        byte[] bytes = str.getBytes();
        a(bytes.length, 2);
        this.f31888h.write(bytes, 0, bytes.length);
    }

    private byte[] a() throws IOException {
        byte[] byteArray;
        byte[] bArr = null;
        try {
            this.f31888h.close();
            byteArray = this.f31888h.toByteArray();
        } catch (IOException unused) {
        }
        try {
            this.f31888h = null;
            return byteArray;
        } catch (IOException unused2) {
            bArr = byteArray;
            return bArr;
        }
    }

    private void a(long j16, int i16) {
        for (int i17 = i16 - 1; i17 >= 0; i17--) {
            a((byte) ((j16 >> (i17 * 8)) & 255));
        }
    }

    public static int a(byte[] bArr) {
        return ((bArr[3] << 24) & (-16777216)) | (bArr[0] & 255) | ((bArr[1] << 8) & 65280) | ((bArr[2] << v2encoder.enumCODEC_vcodec2) & 16711680);
    }

    private static byte[] a(float f16) {
        int iFloatToIntBits = Float.floatToIntBits(f16);
        return new byte[]{(byte) iFloatToIntBits, (byte) (iFloatToIntBits >> 8), (byte) (iFloatToIntBits >> 16), (byte) (iFloatToIntBits >> 24)};
    }

    private static byte[] a(double d16) {
        return new byte[]{(byte) Double.doubleToLongBits(d16), (byte) (r4 >> 8), (byte) (r4 >> 16), (byte) (r4 >> 24), (byte) (r4 >> 32), (byte) (r4 >> 40), (byte) (r4 >> 48), (byte) (r4 >> 56)};
    }

    public static String a(byte[] bArr, String str) {
        try {
            return new String(bArr, str).trim();
        } catch (Exception unused) {
            return null;
        }
    }
}
