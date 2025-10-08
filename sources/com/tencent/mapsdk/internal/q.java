package com.tencent.mapsdk.internal;

import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    private static final int f32285a = 37;

    /* renamed from: b, reason: collision with root package name */
    private static final int f32286b = 17;

    /* renamed from: c, reason: collision with root package name */
    private static final byte[] f32287c;

    /* renamed from: d, reason: collision with root package name */
    private static final byte[] f32288d;

    static {
        byte[] bArr = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};
        byte[] bArr2 = new byte[256];
        byte[] bArr3 = new byte[256];
        for (int i16 = 0; i16 < 256; i16++) {
            bArr2[i16] = bArr[i16 >>> 4];
            bArr3[i16] = bArr[i16 & 15];
        }
        f32287c = bArr2;
        f32288d = bArr3;
    }

    private static int a(byte b16) {
        return b16 + 629;
    }

    private static int b(byte b16, byte b17) {
        if (b16 < b17) {
            return -1;
        }
        return b16 > b17 ? 1 : 0;
    }

    private static int a(char c16) {
        return c16 + '\u0275';
    }

    private static int b(char c16, char c17) {
        if (c16 < c17) {
            return -1;
        }
        return c16 > c17 ? 1 : 0;
    }

    private static int a(int i16) {
        return i16 + 629;
    }

    private static int b(double d16, double d17) {
        if (d16 < d17) {
            return -1;
        }
        return d16 > d17 ? 1 : 0;
    }

    private static int a(long j16) {
        return ((int) (j16 ^ (j16 >> 32))) + 629;
    }

    private static int b(float f16, float f17) {
        if (f16 < f17) {
            return -1;
        }
        return f16 > f17 ? 1 : 0;
    }

    private static int a(short s16) {
        return s16 + 629;
    }

    private static int b(int i16, int i17) {
        if (i16 < i17) {
            return -1;
        }
        return i16 > i17 ? 1 : 0;
    }

    private static int a(boolean z16) {
        return (!z16 ? 1 : 0) + 629;
    }

    private static int b(long j16, long j17) {
        if (j16 < j17) {
            return -1;
        }
        return j16 > j17 ? 1 : 0;
    }

    public static boolean a(byte b16, byte b17) {
        return b16 == b17;
    }

    private static int b(short s16, short s17) {
        if (s16 < s17) {
            return -1;
        }
        return s16 > s17 ? 1 : 0;
    }

    private static boolean a(char c16, char c17) {
        return c16 == c17;
    }

    private static int b(boolean z16, boolean z17) {
        return (z16 ? 1 : 0) - (z17 ? 1 : 0);
    }

    private static boolean a(double d16, double d17) {
        return d16 == d17;
    }

    private static String b(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        int iRemaining = byteBufferWrap.remaining();
        if (iRemaining == 0) {
            return "empty";
        }
        StringBuffer stringBuffer = new StringBuffer((byteBufferWrap.remaining() * 3) - 1);
        int iPosition = byteBufferWrap.position();
        int i16 = byteBufferWrap.get() & 255;
        stringBuffer.append((char) f32287c[i16]);
        stringBuffer.append((char) f32288d[i16]);
        while (true) {
            iRemaining--;
            if (iRemaining > 0) {
                stringBuffer.append(' ');
                int i17 = byteBufferWrap.get() & 255;
                stringBuffer.append((char) f32287c[i17]);
                stringBuffer.append((char) f32288d[i17]);
            } else {
                byteBufferWrap.position(iPosition);
                return stringBuffer.toString();
            }
        }
    }

    private static boolean a(float f16, float f17) {
        return f16 == f17;
    }

    public static boolean a(int i16, int i17) {
        return i16 == i17;
    }

    public static boolean a(long j16, long j17) {
        return j16 == j17;
    }

    public static boolean a(short s16, short s17) {
        return s16 == s17;
    }

    private static boolean a(boolean z16, boolean z17) {
        return z16 == z17;
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj == null) {
            return obj == obj2;
        }
        return obj.equals(obj2);
    }

    private static <T extends Comparable<T>> int a(T t16, T t17) {
        return t16.compareTo(t17);
    }

    private static <T extends Comparable<T>> int a(List<T> list, List<T> list2) {
        Iterator<T> it = list.iterator();
        Iterator<T> it5 = list2.iterator();
        while (it.hasNext() && it5.hasNext()) {
            int iCompareTo = it.next().compareTo(it5.next());
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return b(it.hasNext(), it5.hasNext());
    }

    private static <T extends Comparable<T>> int a(T[] tArr, T[] tArr2) {
        int i16 = 0;
        for (int i17 = 0; i16 < tArr.length && i17 < tArr2.length; i17++) {
            int iCompareTo = tArr[i16].compareTo(tArr2[i17]);
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            i16++;
        }
        return b(tArr.length, tArr2.length);
    }

    private static String b(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        if (iRemaining == 0) {
            return "empty";
        }
        StringBuffer stringBuffer = new StringBuffer((byteBuffer.remaining() * 3) - 1);
        int iPosition = byteBuffer.position();
        int i16 = byteBuffer.get() & 255;
        stringBuffer.append((char) f32287c[i16]);
        stringBuffer.append((char) f32288d[i16]);
        while (true) {
            iRemaining--;
            if (iRemaining > 0) {
                stringBuffer.append(' ');
                int i17 = byteBuffer.get() & 255;
                stringBuffer.append((char) f32287c[i17]);
                stringBuffer.append((char) f32288d[i17]);
            } else {
                byteBuffer.position(iPosition);
                return stringBuffer.toString();
            }
        }
    }

    private static int a(boolean[] zArr, boolean[] zArr2) {
        int i16 = 0;
        for (int i17 = 0; i16 < zArr.length && i17 < zArr2.length; i17++) {
            int iB = b(zArr[i16], zArr2[i17]);
            if (iB != 0) {
                return iB;
            }
            i16++;
        }
        return b(zArr.length, zArr2.length);
    }

    private static int a(byte[] bArr, byte[] bArr2) {
        int i16 = 0;
        for (int i17 = 0; i16 < bArr.length && i17 < bArr2.length; i17++) {
            byte b16 = bArr[i16];
            byte b17 = bArr2[i17];
            int i18 = b16 < b17 ? -1 : b16 > b17 ? 1 : 0;
            if (i18 != 0) {
                return i18;
            }
            i16++;
        }
        return b(bArr.length, bArr2.length);
    }

    private static int a(char[] cArr, char[] cArr2) {
        int i16 = 0;
        for (int i17 = 0; i16 < cArr.length && i17 < cArr2.length; i17++) {
            char c16 = cArr[i16];
            char c17 = cArr2[i17];
            int i18 = c16 < c17 ? -1 : c16 > c17 ? 1 : 0;
            if (i18 != 0) {
                return i18;
            }
            i16++;
        }
        return b(cArr.length, cArr2.length);
    }

    private static int a(short[] sArr, short[] sArr2) {
        int i16 = 0;
        for (int i17 = 0; i16 < sArr.length && i17 < sArr2.length; i17++) {
            short s16 = sArr[i16];
            short s17 = sArr2[i17];
            int i18 = s16 < s17 ? -1 : s16 > s17 ? 1 : 0;
            if (i18 != 0) {
                return i18;
            }
            i16++;
        }
        return b(sArr.length, sArr2.length);
    }

    private static int a(int[] iArr, int[] iArr2) {
        int i16 = 0;
        for (int i17 = 0; i16 < iArr.length && i17 < iArr2.length; i17++) {
            int iB = b(iArr[i16], iArr2[i17]);
            if (iB != 0) {
                return iB;
            }
            i16++;
        }
        return b(iArr.length, iArr2.length);
    }

    private static int a(long[] jArr, long[] jArr2) {
        int i16 = 0;
        for (int i17 = 0; i16 < jArr.length && i17 < jArr2.length; i17++) {
            long j16 = jArr[i16];
            long j17 = jArr2[i17];
            int i18 = j16 < j17 ? -1 : j16 > j17 ? 1 : 0;
            if (i18 != 0) {
                return i18;
            }
            i16++;
        }
        return b(jArr.length, jArr2.length);
    }

    private static int a(float[] fArr, float[] fArr2) {
        int i16 = 0;
        for (int i17 = 0; i16 < fArr.length && i17 < fArr2.length; i17++) {
            float f16 = fArr[i16];
            float f17 = fArr2[i17];
            int i18 = f16 < f17 ? -1 : f16 > f17 ? 1 : 0;
            if (i18 != 0) {
                return i18;
            }
            i16++;
        }
        return b(fArr.length, fArr2.length);
    }

    private static int a(double[] dArr, double[] dArr2) {
        int i16 = 0;
        for (int i17 = 0; i16 < dArr.length && i17 < dArr2.length; i17++) {
            double d16 = dArr[i16];
            double d17 = dArr2[i17];
            int i18 = d16 < d17 ? -1 : d16 > d17 ? 1 : 0;
            if (i18 != 0) {
                return i18;
            }
            i16++;
        }
        return b(dArr.length, dArr2.length);
    }

    private static int a(boolean[] zArr) {
        if (zArr == null) {
            return 629;
        }
        int i16 = 17;
        for (boolean z16 : zArr) {
            i16 = (i16 * 37) + (!z16 ? 1 : 0);
        }
        return i16;
    }

    private static int a(byte[] bArr) {
        if (bArr == null) {
            return 629;
        }
        int i16 = 17;
        for (byte b16 : bArr) {
            i16 = (i16 * 37) + b16;
        }
        return i16;
    }

    private static int a(char[] cArr) {
        if (cArr == null) {
            return 629;
        }
        int i16 = 17;
        for (char c16 : cArr) {
            i16 = (i16 * 37) + c16;
        }
        return i16;
    }

    private static int a(double d16) {
        long jDoubleToLongBits = Double.doubleToLongBits(d16);
        return ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >> 32))) + 629;
    }

    private static int a(double[] dArr) {
        if (dArr == null) {
            return 629;
        }
        int iDoubleToLongBits = 17;
        for (int i16 = 0; i16 < dArr.length; i16++) {
            iDoubleToLongBits = (iDoubleToLongBits * 37) + ((int) (Double.doubleToLongBits(dArr[i16]) ^ (Double.doubleToLongBits(dArr[i16]) >> 32)));
        }
        return iDoubleToLongBits;
    }

    private static int a(float f16) {
        return Float.floatToIntBits(f16) + 629;
    }

    private static int a(float[] fArr) {
        if (fArr == null) {
            return 629;
        }
        int iFloatToIntBits = 17;
        for (float f16 : fArr) {
            iFloatToIntBits = (iFloatToIntBits * 37) + Float.floatToIntBits(f16);
        }
        return iFloatToIntBits;
    }

    private static int a(short[] sArr) {
        if (sArr == null) {
            return 629;
        }
        int i16 = 17;
        for (short s16 : sArr) {
            i16 = (i16 * 37) + s16;
        }
        return i16;
    }

    private static int a(int[] iArr) {
        if (iArr == null) {
            return 629;
        }
        int i16 = 17;
        for (int i17 : iArr) {
            i16 = (i16 * 37) + i17;
        }
        return i16;
    }

    private static int a(long[] jArr) {
        if (jArr == null) {
            return 629;
        }
        int i16 = 17;
        for (long j16 : jArr) {
            i16 = (i16 * 37) + ((int) (j16 ^ (j16 >> 32)));
        }
        return i16;
    }

    private static int a(p[] pVarArr) {
        if (pVarArr == null) {
            return 629;
        }
        int iHashCode = 17;
        for (p pVar : pVarArr) {
            iHashCode = (iHashCode * 37) + pVar.hashCode();
        }
        return iHashCode;
    }

    private static int a(Object obj) {
        while (obj != null) {
            if (obj.getClass().isArray()) {
                if (obj instanceof p[]) {
                    int iHashCode = 17;
                    for (p pVar : (p[]) obj) {
                        iHashCode = (iHashCode * 37) + pVar.hashCode();
                    }
                    return iHashCode;
                }
                obj = (Object[]) obj;
            } else {
                return obj.hashCode() + 629;
            }
        }
        return 629;
    }

    public static byte[] a(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        byte[] bArr = new byte[iPosition];
        System.arraycopy(byteBuffer.array(), 0, bArr, 0, iPosition);
        return bArr;
    }
}
