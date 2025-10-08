package bm5;

import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* loaded from: classes14.dex */
public class o implements Serializable, Comparable {

    /* renamed from: d */
    public transient int f17069d;

    /* renamed from: e */
    public transient String f17070e;

    /* renamed from: f */
    public final byte[] f17071f;

    /* renamed from: h */
    public static final n f17068h = new n(null);

    /* renamed from: g */
    public static final o f17067g = new o(new byte[0]);

    public o(byte[] data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f17071f = data;
    }

    /* JADX WARN: Code restructure failed: missing block: B:154:0x00d7, code lost:
    
        r6 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final bm5.o i(java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bm5.o.i(java.lang.String):bm5.o");
    }

    public static final o j(String decodeHex) {
        kotlin.jvm.internal.o.g(decodeHex, "$this$decodeHex");
        if (!(decodeHex.length() % 2 == 0)) {
            throw new IllegalArgumentException("Unexpected hex string: ".concat(decodeHex).toString());
        }
        int length = decodeHex.length() / 2;
        byte[] bArr = new byte[length];
        for (int i16 = 0; i16 < length; i16++) {
            int i17 = i16 * 2;
            bArr[i16] = (byte) ((cm5.b.a(decodeHex.charAt(i17)) << 4) + cm5.b.a(decodeHex.charAt(i17 + 1)));
        }
        return new o(bArr);
    }

    public static final o p(byte... data) {
        kotlin.jvm.internal.o.g(data, "data");
        byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
        kotlin.jvm.internal.o.f(bArrCopyOf, "java.util.Arrays.copyOf(this, size)");
        return new o(bArrCopyOf);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0030 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0032 A[ORIG_RETURN, RETURN] */
    @Override // java.lang.Comparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int compareTo(java.lang.Object r8) {
        /*
            r7 = this;
            bm5.o r8 = (bm5.o) r8
            java.lang.String r0 = "other"
            kotlin.jvm.internal.o.g(r8, r0)
            int r0 = r7.l()
            int r1 = r8.l()
            int r2 = java.lang.Math.min(r0, r1)
            r3 = 0
            r4 = r3
        L15:
            if (r4 >= r2) goto L2b
            byte r5 = r7.o(r4)
            r5 = r5 & 255(0xff, float:3.57E-43)
            byte r6 = r8.o(r4)
            r6 = r6 & 255(0xff, float:3.57E-43)
            if (r5 != r6) goto L28
            int r4 = r4 + 1
            goto L15
        L28:
            if (r5 >= r6) goto L32
            goto L30
        L2b:
            if (r0 != r1) goto L2e
            goto L33
        L2e:
            if (r0 >= r1) goto L32
        L30:
            r3 = -1
            goto L33
        L32:
            r3 = 1
        L33:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: bm5.o.compareTo(java.lang.Object):int");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            int iL = oVar.l();
            byte[] bArr = this.f17071f;
            if (iL == bArr.length && oVar.r(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public String h() {
        byte[] map = a.f17024a;
        byte[] encodeBase64 = this.f17071f;
        kotlin.jvm.internal.o.g(encodeBase64, "$this$encodeBase64");
        kotlin.jvm.internal.o.g(map, "map");
        byte[] bArr = new byte[((encodeBase64.length + 2) / 3) * 4];
        int length = encodeBase64.length - (encodeBase64.length % 3);
        int i16 = 0;
        int i17 = 0;
        while (i16 < length) {
            int i18 = i16 + 1;
            byte b16 = encodeBase64[i16];
            int i19 = i18 + 1;
            byte b17 = encodeBase64[i18];
            int i26 = i19 + 1;
            byte b18 = encodeBase64[i19];
            int i27 = i17 + 1;
            bArr[i17] = map[(b16 & 255) >> 2];
            int i28 = i27 + 1;
            bArr[i27] = map[((b16 & 3) << 4) | ((b17 & 255) >> 4)];
            int i29 = i28 + 1;
            bArr[i28] = map[((b17 & 15) << 2) | ((b18 & 255) >> 6)];
            i17 = i29 + 1;
            bArr[i29] = map[b18 & 63];
            i16 = i26;
        }
        int length2 = encodeBase64.length - length;
        if (length2 == 1) {
            byte b19 = encodeBase64[i16];
            int i36 = i17 + 1;
            bArr[i17] = map[(b19 & 255) >> 2];
            int i37 = i36 + 1;
            bArr[i36] = map[(b19 & 3) << 4];
            byte b26 = (byte) 61;
            bArr[i37] = b26;
            bArr[i37 + 1] = b26;
        } else if (length2 == 2) {
            int i38 = i16 + 1;
            byte b27 = encodeBase64[i16];
            byte b28 = encodeBase64[i38];
            int i39 = i17 + 1;
            bArr[i17] = map[(b27 & 255) >> 2];
            int i46 = i39 + 1;
            bArr[i39] = map[((b27 & 3) << 4) | ((b28 & 255) >> 4)];
            bArr[i46] = map[(b28 & 15) << 2];
            bArr[i46 + 1] = (byte) 61;
        }
        return new String(bArr, wk5.c.f393260a);
    }

    public int hashCode() {
        int i16 = this.f17069d;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = Arrays.hashCode(this.f17071f);
        this.f17069d = iHashCode;
        return iHashCode;
    }

    public o k(String algorithm) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.o.g(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        messageDigest.update(this.f17071f, 0, l());
        byte[] digestBytes = messageDigest.digest();
        kotlin.jvm.internal.o.f(digestBytes, "digestBytes");
        return new o(digestBytes);
    }

    public int l() {
        return this.f17071f.length;
    }

    public String m() {
        byte[] bArr = this.f17071f;
        char[] cArr = new char[bArr.length * 2];
        int i16 = 0;
        for (byte b16 : bArr) {
            int i17 = i16 + 1;
            char[] cArr2 = cm5.b.f25375a;
            cArr[i16] = cArr2[(b16 >> 4) & 15];
            i16 = i17 + 1;
            cArr[i17] = cArr2[b16 & 15];
        }
        return new String(cArr);
    }

    public byte[] n() {
        return this.f17071f;
    }

    public byte o(int i16) {
        return this.f17071f[i16];
    }

    public boolean q(int i16, o other, int i17, int i18) {
        kotlin.jvm.internal.o.g(other, "other");
        return other.r(i17, this.f17071f, i16, i18);
    }

    public boolean r(int i16, byte[] other, int i17, int i18) {
        kotlin.jvm.internal.o.g(other, "other");
        if (i16 >= 0) {
            byte[] bArr = this.f17071f;
            if (i16 <= bArr.length - i18 && i17 >= 0 && i17 <= other.length - i18 && b.a(bArr, i16, other, i17, i18)) {
                return true;
            }
        }
        return false;
    }

    public o s() {
        byte b16;
        int i16 = 0;
        while (true) {
            byte[] bArr = this.f17071f;
            if (i16 >= bArr.length) {
                return this;
            }
            byte b17 = bArr[i16];
            byte b18 = (byte) 65;
            if (b17 >= b18 && b17 <= (b16 = (byte) 90)) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                kotlin.jvm.internal.o.f(bArrCopyOf, "java.util.Arrays.copyOf(this, size)");
                bArrCopyOf[i16] = (byte) (b17 + 32);
                for (int i17 = i16 + 1; i17 < bArrCopyOf.length; i17++) {
                    byte b19 = bArrCopyOf[i17];
                    if (b19 >= b18 && b19 <= b16) {
                        bArrCopyOf[i17] = (byte) (b19 + 32);
                    }
                }
                return new o(bArrCopyOf);
            }
            i16++;
        }
    }

    public String t() {
        String str = this.f17070e;
        if (str != null) {
            return str;
        }
        byte[] toUtf8String = n();
        kotlin.jvm.internal.o.g(toUtf8String, "$this$toUtf8String");
        String str2 = new String(toUtf8String, wk5.c.f393260a);
        this.f17070e = str2;
        return str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:308:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x01d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 693
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bm5.o.toString():java.lang.String");
    }

    public void u(k buffer, int i16, int i17) {
        kotlin.jvm.internal.o.g(buffer, "buffer");
        buffer.C(this.f17071f, i16, i17);
    }
}
