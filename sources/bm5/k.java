package bm5;

import com.tencent.wcdb.core.Database;
import io.flutter.embedding.android.KeyboardMap;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* loaded from: classes14.dex */
public final class k implements m, l, Cloneable, ByteChannel {

    /* renamed from: d */
    public c0 f17065d;

    /* renamed from: e */
    public long f17066e;

    public k A(o byteString) {
        kotlin.jvm.internal.o.g(byteString, "byteString");
        byteString.u(this, 0, byteString.l());
        return this;
    }

    public k B(byte[] source) {
        kotlin.jvm.internal.o.g(source, "source");
        C(source, 0, source.length);
        return this;
    }

    public k C(byte[] source, int i16, int i17) {
        kotlin.jvm.internal.o.g(source, "source");
        long j16 = i17;
        b.b(source.length, i16, j16);
        int i18 = i17 + i16;
        while (i16 < i18) {
            c0 c0VarZ = z(1);
            int iMin = Math.min(i18 - i16, 8192 - c0VarZ.f17031c);
            int i19 = i16 + iMin;
            ph5.v.h(source, c0VarZ.f17029a, c0VarZ.f17031c, i16, i19);
            c0VarZ.f17031c += iMin;
            i16 = i19;
        }
        this.f17066e += j16;
        return this;
    }

    @Override // bm5.f0
    public void C1(k source, long j16) {
        int i16;
        c0 c0VarB;
        kotlin.jvm.internal.o.g(source, "source");
        if (!(source != this)) {
            throw new IllegalArgumentException("source == this".toString());
        }
        b.b(source.f17066e, 0L, j16);
        while (j16 > 0) {
            c0 c0Var = source.f17065d;
            kotlin.jvm.internal.o.d(c0Var);
            int i17 = c0Var.f17031c;
            kotlin.jvm.internal.o.d(source.f17065d);
            if (j16 < i17 - r3.f17030b) {
                c0 c0Var2 = this.f17065d;
                c0 c0Var3 = c0Var2 != null ? c0Var2.f17035g : null;
                if (c0Var3 != null && c0Var3.f17033e) {
                    if ((c0Var3.f17031c + j16) - (c0Var3.f17032d ? 0 : c0Var3.f17030b) <= 8192) {
                        c0 c0Var4 = source.f17065d;
                        kotlin.jvm.internal.o.d(c0Var4);
                        c0Var4.d(c0Var3, (int) j16);
                        source.f17066e -= j16;
                        this.f17066e += j16;
                        return;
                    }
                }
                c0 c0Var5 = source.f17065d;
                kotlin.jvm.internal.o.d(c0Var5);
                int i18 = (int) j16;
                if (!(i18 > 0 && i18 <= c0Var5.f17031c - c0Var5.f17030b)) {
                    throw new IllegalArgumentException("byteCount out of range".toString());
                }
                if (i18 >= 1024) {
                    c0VarB = c0Var5.c();
                } else {
                    c0VarB = d0.b();
                    int i19 = c0Var5.f17030b;
                    ph5.v.h(c0Var5.f17029a, c0VarB.f17029a, 0, i19, i19 + i18);
                }
                c0VarB.f17031c = c0VarB.f17030b + i18;
                c0Var5.f17030b += i18;
                c0 c0Var6 = c0Var5.f17035g;
                kotlin.jvm.internal.o.d(c0Var6);
                c0Var6.b(c0VarB);
                source.f17065d = c0VarB;
            }
            c0 c0Var7 = source.f17065d;
            kotlin.jvm.internal.o.d(c0Var7);
            long j17 = c0Var7.f17031c - c0Var7.f17030b;
            source.f17065d = c0Var7.a();
            c0 c0Var8 = this.f17065d;
            if (c0Var8 == null) {
                this.f17065d = c0Var7;
                c0Var7.f17035g = c0Var7;
                c0Var7.f17034f = c0Var7;
            } else {
                c0 c0Var9 = c0Var8.f17035g;
                kotlin.jvm.internal.o.d(c0Var9);
                c0Var9.b(c0Var7);
                c0 c0Var10 = c0Var7.f17035g;
                if (!(c0Var10 != c0Var7)) {
                    throw new IllegalStateException("cannot compact".toString());
                }
                kotlin.jvm.internal.o.d(c0Var10);
                if (c0Var10.f17033e) {
                    int i26 = c0Var7.f17031c - c0Var7.f17030b;
                    c0 c0Var11 = c0Var7.f17035g;
                    kotlin.jvm.internal.o.d(c0Var11);
                    int i27 = 8192 - c0Var11.f17031c;
                    c0 c0Var12 = c0Var7.f17035g;
                    kotlin.jvm.internal.o.d(c0Var12);
                    if (c0Var12.f17032d) {
                        i16 = 0;
                    } else {
                        c0 c0Var13 = c0Var7.f17035g;
                        kotlin.jvm.internal.o.d(c0Var13);
                        i16 = c0Var13.f17030b;
                    }
                    if (i26 <= i27 + i16) {
                        c0 c0Var14 = c0Var7.f17035g;
                        kotlin.jvm.internal.o.d(c0Var14);
                        c0Var7.d(c0Var14, i26);
                        c0Var7.a();
                        d0.a(c0Var7);
                    }
                }
            }
            source.f17066e -= j17;
            this.f17066e += j17;
            j16 -= j17;
        }
    }

    public long D(h0 source) {
        kotlin.jvm.internal.o.g(source, "source");
        long j16 = 0;
        while (true) {
            long jF0 = source.f0(this, 8192);
            if (jF0 == -1) {
                return j16;
            }
            j16 += jF0;
        }
    }

    @Override // bm5.l
    public l D0() {
        return this;
    }

    public k E(int i16) {
        c0 c0VarZ = z(1);
        int i17 = c0VarZ.f17031c;
        c0VarZ.f17031c = i17 + 1;
        c0VarZ.f17029a[i17] = (byte) i16;
        this.f17066e++;
        return this;
    }

    @Override // bm5.m
    public o G(long j16) throws EOFException {
        if (!(j16 >= 0 && j16 <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(("byteCount: " + j16).toString());
        }
        if (this.f17066e < j16) {
            throw new EOFException();
        }
        if (j16 < 4096) {
            return new o(k(j16));
        }
        o oVarY = y((int) j16);
        skip(j16);
        return oVarY;
    }

    @Override // bm5.m
    public String G0(long j16) throws EOFException {
        if (!(j16 >= 0)) {
            throw new IllegalArgumentException(("limit < 0: " + j16).toString());
        }
        long j17 = Database.DictDefaultMatchValue;
        if (j16 != Database.DictDefaultMatchValue) {
            j17 = j16 + 1;
        }
        byte b16 = (byte) 10;
        long jF = f(b16, 0L, j17);
        if (jF != -1) {
            return cm5.a.a(this, jF);
        }
        if (j17 < this.f17066e && c(j17 - 1) == ((byte) 13) && c(j17) == b16) {
            return cm5.a.a(this, j17);
        }
        k kVar = new k();
        b(kVar, 0L, Math.min(32, this.f17066e));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f17066e, j16) + " content=" + kVar.t().m() + '\u2026');
    }

    @Override // bm5.l
    /* renamed from: J */
    public k x(long j16) {
        boolean z16;
        byte[] bArr;
        if (j16 == 0) {
            E(48);
        } else {
            int i16 = 1;
            if (j16 < 0) {
                j16 = -j16;
                if (j16 < 0) {
                    P("-9223372036854775808");
                } else {
                    z16 = true;
                }
            } else {
                z16 = false;
            }
            if (j16 >= 100000000) {
                i16 = j16 < 1000000000000L ? j16 < 10000000000L ? j16 < 1000000000 ? 9 : 10 : j16 < 100000000000L ? 11 : 12 : j16 < 1000000000000000L ? j16 < 10000000000000L ? 13 : j16 < 100000000000000L ? 14 : 15 : j16 < 100000000000000000L ? j16 < 10000000000000000L ? 16 : 17 : j16 < 1000000000000000000L ? 18 : 19;
            } else if (j16 >= 10000) {
                i16 = j16 < 1000000 ? j16 < 100000 ? 5 : 6 : j16 < 10000000 ? 7 : 8;
            } else if (j16 >= 100) {
                i16 = j16 < 1000 ? 3 : 4;
            } else if (j16 >= 10) {
                i16 = 2;
            }
            if (z16) {
                i16++;
            }
            c0 c0VarZ = z(i16);
            int i17 = c0VarZ.f17031c + i16;
            while (true) {
                bArr = c0VarZ.f17029a;
                if (j16 == 0) {
                    break;
                }
                long j17 = 10;
                i17--;
                bArr[i17] = cm5.a.f25374a[(int) (j16 % j17)];
                j16 /= j17;
            }
            if (z16) {
                bArr[i17 - 1] = (byte) 45;
            }
            c0VarZ.f17031c += i16;
            this.f17066e += i16;
        }
        return this;
    }

    @Override // bm5.l
    public /* bridge */ /* synthetic */ l J0(String str) {
        P(str);
        return this;
    }

    @Override // bm5.l
    /* renamed from: K */
    public k U(long j16) {
        if (j16 == 0) {
            E(48);
        } else {
            long j17 = (j16 >>> 1) | j16;
            long j18 = j17 | (j17 >>> 2);
            long j19 = j18 | (j18 >>> 4);
            long j26 = j19 | (j19 >>> 8);
            long j27 = j26 | (j26 >>> 16);
            long j28 = j27 | (j27 >>> 32);
            long j29 = j28 - ((j28 >>> 1) & 6148914691236517205L);
            long j36 = ((j29 >>> 2) & 3689348814741910323L) + (j29 & 3689348814741910323L);
            long j37 = ((j36 >>> 4) + j36) & 1085102592571150095L;
            long j38 = j37 + (j37 >>> 8);
            long j39 = j38 + (j38 >>> 16);
            int i16 = (int) ((((j39 & 63) + ((j39 >>> 32) & 63)) + 3) / 4);
            c0 c0VarZ = z(i16);
            int i17 = c0VarZ.f17031c;
            for (int i18 = (i17 + i16) - 1; i18 >= i17; i18--) {
                c0VarZ.f17029a[i18] = cm5.a.f25374a[(int) (15 & j16)];
                j16 >>>= 4;
            }
            c0VarZ.f17031c += i16;
            this.f17066e += i16;
        }
        return this;
    }

    public k M(int i16) {
        c0 c0VarZ = z(4);
        int i17 = c0VarZ.f17031c;
        int i18 = i17 + 1;
        byte[] bArr = c0VarZ.f17029a;
        bArr[i17] = (byte) ((i16 >>> 24) & 255);
        int i19 = i18 + 1;
        bArr[i18] = (byte) ((i16 >>> 16) & 255);
        int i26 = i19 + 1;
        bArr[i19] = (byte) ((i16 >>> 8) & 255);
        bArr[i26] = (byte) (i16 & 255);
        c0VarZ.f17031c = i26 + 1;
        this.f17066e += 4;
        return this;
    }

    public k N(int i16) {
        c0 c0VarZ = z(2);
        int i17 = c0VarZ.f17031c;
        int i18 = i17 + 1;
        byte[] bArr = c0VarZ.f17029a;
        bArr[i17] = (byte) ((i16 >>> 8) & 255);
        bArr[i18] = (byte) (i16 & 255);
        c0VarZ.f17031c = i18 + 1;
        this.f17066e += 2;
        return this;
    }

    public k P(String string) {
        kotlin.jvm.internal.o.g(string, "string");
        Q(string, 0, string.length());
        return this;
    }

    public k Q(String string, int i16, int i17) {
        kotlin.jvm.internal.o.g(string, "string");
        if (!(i16 >= 0)) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i16).toString());
        }
        if (!(i17 >= i16)) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i17 + " < " + i16).toString());
        }
        if (!(i17 <= string.length())) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i17 + " > " + string.length()).toString());
        }
        while (i16 < i17) {
            char cCharAt = string.charAt(i16);
            if (cCharAt < '\u0080') {
                c0 c0VarZ = z(1);
                int i18 = c0VarZ.f17031c - i16;
                int iMin = Math.min(i17, 8192 - i18);
                int i19 = i16 + 1;
                byte[] bArr = c0VarZ.f17029a;
                bArr[i16 + i18] = (byte) cCharAt;
                while (i19 < iMin) {
                    char cCharAt2 = string.charAt(i19);
                    if (cCharAt2 >= '\u0080') {
                        break;
                    }
                    bArr[i19 + i18] = (byte) cCharAt2;
                    i19++;
                }
                int i26 = c0VarZ.f17031c;
                int i27 = (i18 + i19) - i26;
                c0VarZ.f17031c = i26 + i27;
                this.f17066e += i27;
                i16 = i19;
            } else {
                if (cCharAt < '\u0800') {
                    c0 c0VarZ2 = z(2);
                    int i28 = c0VarZ2.f17031c;
                    byte[] bArr2 = c0VarZ2.f17029a;
                    bArr2[i28] = (byte) ((cCharAt >> 6) | 192);
                    bArr2[i28 + 1] = (byte) ((cCharAt & '?') | 128);
                    c0VarZ2.f17031c = i28 + 2;
                    this.f17066e += 2;
                } else if (cCharAt < '\ud800' || cCharAt > '\udfff') {
                    c0 c0VarZ3 = z(3);
                    int i29 = c0VarZ3.f17031c;
                    byte[] bArr3 = c0VarZ3.f17029a;
                    bArr3[i29] = (byte) ((cCharAt >> '\f') | 224);
                    bArr3[i29 + 1] = (byte) ((63 & (cCharAt >> 6)) | 128);
                    bArr3[i29 + 2] = (byte) ((cCharAt & '?') | 128);
                    c0VarZ3.f17031c = i29 + 3;
                    this.f17066e += 3;
                } else {
                    int i36 = i16 + 1;
                    char cCharAt3 = i36 < i17 ? string.charAt(i36) : (char) 0;
                    if (cCharAt > '\udbff' || '\udc00' > cCharAt3 || '\udfff' < cCharAt3) {
                        E(63);
                        i16 = i36;
                    } else {
                        int i37 = (((cCharAt & '\u03ff') << 10) | (cCharAt3 & '\u03ff')) + 65536;
                        c0 c0VarZ4 = z(4);
                        int i38 = c0VarZ4.f17031c;
                        byte[] bArr4 = c0VarZ4.f17029a;
                        bArr4[i38] = (byte) ((i37 >> 18) | 240);
                        bArr4[i38 + 1] = (byte) (((i37 >> 12) & 63) | 128);
                        bArr4[i38 + 2] = (byte) (((i37 >> 6) & 63) | 128);
                        bArr4[i38 + 3] = (byte) ((i37 & 63) | 128);
                        c0VarZ4.f17031c = i38 + 4;
                        this.f17066e += 4;
                        i16 += 2;
                    }
                }
                i16++;
            }
        }
        return this;
    }

    public k S(int i16) {
        String str;
        if (i16 < 128) {
            E(i16);
        } else if (i16 < 2048) {
            c0 c0VarZ = z(2);
            int i17 = c0VarZ.f17031c;
            byte[] bArr = c0VarZ.f17029a;
            bArr[i17] = (byte) ((i16 >> 6) | 192);
            bArr[i17 + 1] = (byte) ((i16 & 63) | 128);
            c0VarZ.f17031c = i17 + 2;
            this.f17066e += 2;
        } else if (55296 <= i16 && 57343 >= i16) {
            E(63);
        } else if (i16 < 65536) {
            c0 c0VarZ2 = z(3);
            int i18 = c0VarZ2.f17031c;
            byte[] bArr2 = c0VarZ2.f17029a;
            bArr2[i18] = (byte) ((i16 >> 12) | 224);
            bArr2[i18 + 1] = (byte) (((i16 >> 6) & 63) | 128);
            bArr2[i18 + 2] = (byte) ((i16 & 63) | 128);
            c0VarZ2.f17031c = i18 + 3;
            this.f17066e += 3;
        } else {
            if (i16 > 1114111) {
                StringBuilder sb6 = new StringBuilder("Unexpected code point: 0x");
                if (i16 != 0) {
                    char[] cArr = cm5.b.f25375a;
                    int i19 = 0;
                    char[] cArr2 = {cArr[(i16 >> 28) & 15], cArr[(i16 >> 24) & 15], cArr[(i16 >> 20) & 15], cArr[(i16 >> 16) & 15], cArr[(i16 >> 12) & 15], cArr[(i16 >> 8) & 15], cArr[(i16 >> 4) & 15], cArr[i16 & 15]};
                    while (i19 < 8 && cArr2[i19] == '0') {
                        i19++;
                    }
                    str = new String(cArr2, i19, 8 - i19);
                } else {
                    str = "0";
                }
                sb6.append(str);
                throw new IllegalArgumentException(sb6.toString());
            }
            c0 c0VarZ3 = z(4);
            int i26 = c0VarZ3.f17031c;
            byte[] bArr3 = c0VarZ3.f17029a;
            bArr3[i26] = (byte) ((i16 >> 18) | 240);
            bArr3[i26 + 1] = (byte) (((i16 >> 12) & 63) | 128);
            bArr3[i26 + 2] = (byte) (((i16 >> 6) & 63) | 128);
            bArr3[i26 + 3] = (byte) ((i16 & 63) | 128);
            c0VarZ3.f17031c = i26 + 4;
            this.f17066e += 4;
        }
        return this;
    }

    @Override // bm5.m
    public String V0() {
        return G0(Database.DictDefaultMatchValue);
    }

    public final long a() {
        long j16 = this.f17066e;
        if (j16 == 0) {
            return 0L;
        }
        c0 c0Var = this.f17065d;
        kotlin.jvm.internal.o.d(c0Var);
        c0 c0Var2 = c0Var.f17035g;
        kotlin.jvm.internal.o.d(c0Var2);
        if (c0Var2.f17031c < 8192 && c0Var2.f17033e) {
            j16 -= r3 - c0Var2.f17030b;
        }
        return j16;
    }

    public final k b(k out, long j16, long j17) {
        kotlin.jvm.internal.o.g(out, "out");
        b.b(this.f17066e, j16, j17);
        if (j17 != 0) {
            out.f17066e += j17;
            c0 c0Var = this.f17065d;
            while (true) {
                kotlin.jvm.internal.o.d(c0Var);
                int i16 = c0Var.f17031c;
                int i17 = c0Var.f17030b;
                if (j16 < i16 - i17) {
                    break;
                }
                j16 -= i16 - i17;
                c0Var = c0Var.f17034f;
            }
            while (j17 > 0) {
                kotlin.jvm.internal.o.d(c0Var);
                c0 c0VarC = c0Var.c();
                int i18 = c0VarC.f17030b + ((int) j16);
                c0VarC.f17030b = i18;
                c0VarC.f17031c = Math.min(i18 + ((int) j17), c0VarC.f17031c);
                c0 c0Var2 = out.f17065d;
                if (c0Var2 == null) {
                    c0VarC.f17035g = c0VarC;
                    c0VarC.f17034f = c0VarC;
                    out.f17065d = c0VarC;
                } else {
                    kotlin.jvm.internal.o.d(c0Var2);
                    c0 c0Var3 = c0Var2.f17035g;
                    kotlin.jvm.internal.o.d(c0Var3);
                    c0Var3.b(c0VarC);
                }
                j17 -= c0VarC.f17031c - c0VarC.f17030b;
                c0Var = c0Var.f17034f;
                j16 = 0;
            }
        }
        return this;
    }

    public final byte c(long j16) {
        b.b(this.f17066e, j16, 1L);
        c0 c0Var = this.f17065d;
        if (c0Var == null) {
            kotlin.jvm.internal.o.d(null);
            throw null;
        }
        long j17 = this.f17066e;
        if (j17 - j16 < j16) {
            while (j17 > j16) {
                c0Var = c0Var.f17035g;
                kotlin.jvm.internal.o.d(c0Var);
                j17 -= c0Var.f17031c - c0Var.f17030b;
            }
            return c0Var.f17029a[(int) ((c0Var.f17030b + j16) - j17)];
        }
        long j18 = 0;
        while (true) {
            int i16 = c0Var.f17031c;
            int i17 = c0Var.f17030b;
            long j19 = (i16 - i17) + j18;
            if (j19 > j16) {
                return c0Var.f17029a[(int) ((i17 + j16) - j18)];
            }
            c0Var = c0Var.f17034f;
            kotlin.jvm.internal.o.d(c0Var);
            j18 = j19;
        }
    }

    public Object clone() {
        k kVar = new k();
        if (this.f17066e != 0) {
            c0 c0Var = this.f17065d;
            kotlin.jvm.internal.o.d(c0Var);
            c0 c0VarC = c0Var.c();
            kVar.f17065d = c0VarC;
            c0VarC.f17035g = c0VarC;
            c0VarC.f17034f = c0VarC;
            for (c0 c0Var2 = c0Var.f17034f; c0Var2 != c0Var; c0Var2 = c0Var2.f17034f) {
                c0 c0Var3 = c0VarC.f17035g;
                kotlin.jvm.internal.o.d(c0Var3);
                kotlin.jvm.internal.o.d(c0Var2);
                c0Var3.b(c0Var2.c());
            }
            kVar.f17066e = this.f17066e;
        }
        return kVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, bm5.f0
    public void close() {
    }

    @Override // bm5.m
    public boolean d(long j16) {
        return this.f17066e >= j16;
    }

    @Override // bm5.m
    public void d1(long j16) throws EOFException {
        if (this.f17066e < j16) {
            throw new EOFException();
        }
    }

    @Override // bm5.l
    public /* bridge */ /* synthetic */ l e(int i16) {
        E(i16);
        return this;
    }

    @Override // bm5.m
    public long e1(f0 sink) {
        kotlin.jvm.internal.o.g(sink, "sink");
        long j16 = this.f17066e;
        if (j16 > 0) {
            sink.C1(this, j16);
        }
        return j16;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof k) {
                long j16 = this.f17066e;
                k kVar = (k) obj;
                if (j16 == kVar.f17066e) {
                    if (j16 != 0) {
                        c0 c0Var = this.f17065d;
                        kotlin.jvm.internal.o.d(c0Var);
                        c0 c0Var2 = kVar.f17065d;
                        kotlin.jvm.internal.o.d(c0Var2);
                        int i16 = c0Var.f17030b;
                        int i17 = c0Var2.f17030b;
                        long j17 = 0;
                        while (j17 < this.f17066e) {
                            long jMin = Math.min(c0Var.f17031c - i16, c0Var2.f17031c - i17);
                            long j18 = 0;
                            while (j18 < jMin) {
                                int i18 = i16 + 1;
                                byte b16 = c0Var.f17029a[i16];
                                int i19 = i17 + 1;
                                if (b16 == c0Var2.f17029a[i17]) {
                                    j18++;
                                    i17 = i19;
                                    i16 = i18;
                                }
                            }
                            if (i16 == c0Var.f17031c) {
                                c0 c0Var3 = c0Var.f17034f;
                                kotlin.jvm.internal.o.d(c0Var3);
                                i16 = c0Var3.f17030b;
                                c0Var = c0Var3;
                            }
                            if (i17 == c0Var2.f17031c) {
                                c0Var2 = c0Var2.f17034f;
                                kotlin.jvm.internal.o.d(c0Var2);
                                i17 = c0Var2.f17030b;
                            }
                            j17 += jMin;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public long f(byte b16, long j16, long j17) {
        c0 c0Var;
        long j18 = 0;
        if (!(0 <= j16 && j17 >= j16)) {
            throw new IllegalArgumentException(("size=" + this.f17066e + " fromIndex=" + j16 + " toIndex=" + j17).toString());
        }
        long j19 = this.f17066e;
        if (j17 > j19) {
            j17 = j19;
        }
        if (j16 == j17 || (c0Var = this.f17065d) == null) {
            return -1L;
        }
        if (j19 - j16 < j16) {
            while (j19 > j16) {
                c0Var = c0Var.f17035g;
                kotlin.jvm.internal.o.d(c0Var);
                j19 -= c0Var.f17031c - c0Var.f17030b;
            }
            while (j19 < j17) {
                int iMin = (int) Math.min(c0Var.f17031c, (c0Var.f17030b + j17) - j19);
                for (int i16 = (int) ((c0Var.f17030b + j16) - j19); i16 < iMin; i16++) {
                    if (c0Var.f17029a[i16] == b16) {
                        return (i16 - c0Var.f17030b) + j19;
                    }
                }
                j19 += c0Var.f17031c - c0Var.f17030b;
                c0Var = c0Var.f17034f;
                kotlin.jvm.internal.o.d(c0Var);
                j16 = j19;
            }
            return -1L;
        }
        while (true) {
            long j26 = (c0Var.f17031c - c0Var.f17030b) + j18;
            if (j26 > j16) {
                break;
            }
            c0Var = c0Var.f17034f;
            kotlin.jvm.internal.o.d(c0Var);
            j18 = j26;
        }
        while (j18 < j17) {
            int iMin2 = (int) Math.min(c0Var.f17031c, (c0Var.f17030b + j17) - j18);
            for (int i17 = (int) ((c0Var.f17030b + j16) - j18); i17 < iMin2; i17++) {
                if (c0Var.f17029a[i17] == b16) {
                    return (i17 - c0Var.f17030b) + j18;
                }
            }
            j18 += c0Var.f17031c - c0Var.f17030b;
            c0Var = c0Var.f17034f;
            kotlin.jvm.internal.o.d(c0Var);
            j16 = j18;
        }
        return -1L;
    }

    @Override // bm5.h0
    public long f0(k sink, long j16) {
        kotlin.jvm.internal.o.g(sink, "sink");
        if (!(j16 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j16).toString());
        }
        long j17 = this.f17066e;
        if (j17 == 0) {
            return -1L;
        }
        if (j16 > j17) {
            j16 = j17;
        }
        sink.C1(this, j16);
        return j16;
    }

    @Override // bm5.l, bm5.f0, java.io.Flushable
    public void flush() {
    }

    @Override // bm5.m
    public k getBuffer() {
        return this;
    }

    @Override // bm5.h0
    public j0 h() {
        return j0.f17061d;
    }

    public int hashCode() {
        c0 c0Var = this.f17065d;
        if (c0Var == null) {
            return 0;
        }
        int i16 = 1;
        do {
            int i17 = c0Var.f17031c;
            for (int i18 = c0Var.f17030b; i18 < i17; i18++) {
                i16 = (i16 * 31) + c0Var.f17029a[i18];
            }
            c0Var = c0Var.f17034f;
            kotlin.jvm.internal.o.d(c0Var);
        } while (c0Var != this.f17065d);
        return i16;
    }

    public int i(byte[] sink, int i16, int i17) {
        kotlin.jvm.internal.o.g(sink, "sink");
        b.b(sink.length, i16, i17);
        c0 c0Var = this.f17065d;
        if (c0Var == null) {
            return -1;
        }
        int iMin = Math.min(i17, c0Var.f17031c - c0Var.f17030b);
        int i18 = c0Var.f17030b;
        ph5.v.h(c0Var.f17029a, sink, i16, i18, i18 + iMin);
        int i19 = c0Var.f17030b + iMin;
        c0Var.f17030b = i19;
        this.f17066e -= iMin;
        if (i19 != c0Var.f17031c) {
            return iMin;
        }
        this.f17065d = c0Var.a();
        d0.a(c0Var);
        return iMin;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public final i j(i unsafeCursor) {
        kotlin.jvm.internal.o.g(unsafeCursor, "unsafeCursor");
        byte[] bArr = cm5.a.f25374a;
        if (!(unsafeCursor.f17053d == null)) {
            throw new IllegalStateException("already attached to a buffer".toString());
        }
        unsafeCursor.f17053d = this;
        unsafeCursor.f17054e = true;
        return unsafeCursor;
    }

    public byte[] k(long j16) throws EOFException {
        if (!(j16 >= 0 && j16 <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(("byteCount: " + j16).toString());
        }
        if (this.f17066e < j16) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j16];
        readFully(bArr);
        return bArr;
    }

    @Override // bm5.m
    public k l() {
        return this;
    }

    @Override // bm5.l
    public /* bridge */ /* synthetic */ l m(int i16) {
        M(i16);
        return this;
    }

    @Override // bm5.l
    public /* bridge */ /* synthetic */ l m1(int i16) {
        N(i16);
        return this;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer sink) {
        kotlin.jvm.internal.o.g(sink, "sink");
        c0 c0Var = this.f17065d;
        if (c0Var == null) {
            return -1;
        }
        int iMin = Math.min(sink.remaining(), c0Var.f17031c - c0Var.f17030b);
        sink.put(c0Var.f17029a, c0Var.f17030b, iMin);
        int i16 = c0Var.f17030b + iMin;
        c0Var.f17030b = i16;
        this.f17066e -= iMin;
        if (i16 == c0Var.f17031c) {
            this.f17065d = c0Var.a();
            d0.a(c0Var);
        }
        return iMin;
    }

    @Override // bm5.m
    public byte readByte() throws EOFException {
        if (this.f17066e == 0) {
            throw new EOFException();
        }
        c0 c0Var = this.f17065d;
        kotlin.jvm.internal.o.d(c0Var);
        int i16 = c0Var.f17030b;
        int i17 = c0Var.f17031c;
        int i18 = i16 + 1;
        byte b16 = c0Var.f17029a[i16];
        this.f17066e--;
        if (i18 == i17) {
            this.f17065d = c0Var.a();
            d0.a(c0Var);
        } else {
            c0Var.f17030b = i18;
        }
        return b16;
    }

    @Override // bm5.m
    public void readFully(byte[] sink) throws EOFException {
        kotlin.jvm.internal.o.g(sink, "sink");
        int i16 = 0;
        while (i16 < sink.length) {
            int i17 = i(sink, i16, sink.length - i16);
            if (i17 == -1) {
                throw new EOFException();
            }
            i16 += i17;
        }
    }

    @Override // bm5.m
    public int readInt() throws EOFException {
        if (this.f17066e < 4) {
            throw new EOFException();
        }
        c0 c0Var = this.f17065d;
        kotlin.jvm.internal.o.d(c0Var);
        int i16 = c0Var.f17030b;
        int i17 = c0Var.f17031c;
        if (i17 - i16 < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        int i18 = i16 + 1;
        byte[] bArr = c0Var.f17029a;
        int i19 = i18 + 1;
        int i26 = ((bArr[i16] & 255) << 24) | ((bArr[i18] & 255) << 16);
        int i27 = i19 + 1;
        int i28 = i26 | ((bArr[i19] & 255) << 8);
        int i29 = i27 + 1;
        int i36 = i28 | (bArr[i27] & 255);
        this.f17066e -= 4;
        if (i29 == i17) {
            this.f17065d = c0Var.a();
            d0.a(c0Var);
        } else {
            c0Var.f17030b = i29;
        }
        return i36;
    }

    @Override // bm5.m
    public long readLong() throws EOFException {
        if (this.f17066e < 8) {
            throw new EOFException();
        }
        c0 c0Var = this.f17065d;
        kotlin.jvm.internal.o.d(c0Var);
        int i16 = c0Var.f17030b;
        int i17 = c0Var.f17031c;
        if (i17 - i16 < 8) {
            return ((readInt() & KeyboardMap.kValueMask) << 32) | (KeyboardMap.kValueMask & readInt());
        }
        byte[] bArr = c0Var.f17029a;
        long j16 = (bArr[i16] & 255) << 56;
        long j17 = j16 | ((bArr[r5] & 255) << 48);
        long j18 = j17 | ((bArr[r1] & 255) << 40);
        int i18 = i16 + 1 + 1 + 1 + 1;
        long j19 = ((bArr[r5] & 255) << 32) | j18;
        long j26 = j19 | ((bArr[i18] & 255) << 24);
        long j27 = j26 | ((bArr[r8] & 255) << 16);
        long j28 = j27 | ((bArr[r1] & 255) << 8);
        int i19 = i18 + 1 + 1 + 1 + 1;
        long j29 = j28 | (bArr[r8] & 255);
        this.f17066e -= 8;
        if (i19 == i17) {
            this.f17065d = c0Var.a();
            d0.a(c0Var);
        } else {
            c0Var.f17030b = i19;
        }
        return j29;
    }

    @Override // bm5.m
    public short readShort() throws EOFException {
        if (this.f17066e < 2) {
            throw new EOFException();
        }
        c0 c0Var = this.f17065d;
        kotlin.jvm.internal.o.d(c0Var);
        int i16 = c0Var.f17030b;
        int i17 = c0Var.f17031c;
        if (i17 - i16 < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        int i18 = i16 + 1;
        byte[] bArr = c0Var.f17029a;
        int i19 = i18 + 1;
        int i26 = ((bArr[i16] & 255) << 8) | (bArr[i18] & 255);
        this.f17066e -= 2;
        if (i19 == i17) {
            this.f17065d = c0Var.a();
            d0.a(c0Var);
        } else {
            c0Var.f17030b = i19;
        }
        return (short) i26;
    }

    @Override // bm5.m
    public void skip(long j16) throws EOFException {
        while (j16 > 0) {
            c0 c0Var = this.f17065d;
            if (c0Var == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j16, c0Var.f17031c - c0Var.f17030b);
            long j17 = iMin;
            this.f17066e -= j17;
            j16 -= j17;
            int i16 = c0Var.f17030b + iMin;
            c0Var.f17030b = i16;
            if (i16 == c0Var.f17031c) {
                this.f17065d = c0Var.a();
                d0.a(c0Var);
            }
        }
    }

    public o t() {
        return G(this.f17066e);
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00a9 A[EDGE_INSN: B:94:0x00a9->B:88:0x00a9 BREAK  A[LOOP:0: B:55:0x000c->B:96:?], SYNTHETIC] */
    @Override // bm5.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long t0() throws java.io.EOFException {
        /*
            r14 = this;
            long r0 = r14.f17066e
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lb0
            r0 = 0
            r1 = r0
            r4 = r1
            r5 = r2
        Lc:
            bm5.c0 r7 = r14.f17065d
            kotlin.jvm.internal.o.d(r7)
            int r8 = r7.f17030b
            int r9 = r7.f17031c
        L15:
            if (r8 >= r9) goto L95
            byte[] r10 = r7.f17029a
            r10 = r10[r8]
            r11 = 48
            byte r11 = (byte) r11
            if (r10 < r11) goto L28
            r12 = 57
            byte r12 = (byte) r12
            if (r10 > r12) goto L28
            int r11 = r10 - r11
            goto L41
        L28:
            r11 = 97
            byte r11 = (byte) r11
            if (r10 < r11) goto L33
            r12 = 102(0x66, float:1.43E-43)
            byte r12 = (byte) r12
            if (r10 > r12) goto L33
            goto L3d
        L33:
            r11 = 65
            byte r11 = (byte) r11
            if (r10 < r11) goto L6d
            r12 = 70
            byte r12 = (byte) r12
            if (r10 > r12) goto L6d
        L3d:
            int r11 = r10 - r11
            int r11 = r11 + 10
        L41:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r5
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 != 0) goto L51
            r10 = 4
            long r5 = r5 << r10
            long r10 = (long) r11
            long r5 = r5 | r10
            int r8 = r8 + 1
            int r1 = r1 + 1
            goto L15
        L51:
            bm5.k r0 = new bm5.k
            r0.<init>()
            bm5.k r0 = r0.U(r5)
            r0.E(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.String r0 = r0.v()
            java.lang.String r2 = "Number too large: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        L6d:
            r4 = 1
            if (r1 == 0) goto L71
            goto L95
        L71:
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            r2 = 2
            char[] r2 = new char[r2]
            char[] r3 = cm5.b.f25375a
            int r5 = r10 >> 4
            r5 = r5 & 15
            char r5 = r3[r5]
            r2[r0] = r5
            r0 = r10 & 15
            char r0 = r3[r0]
            r2[r4] = r0
            java.lang.String r0 = new java.lang.String
            r0.<init>(r2)
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        L95:
            if (r8 != r9) goto La1
            bm5.c0 r8 = r7.a()
            r14.f17065d = r8
            bm5.d0.a(r7)
            goto La3
        La1:
            r7.f17030b = r8
        La3:
            if (r4 != 0) goto La9
            bm5.c0 r7 = r14.f17065d
            if (r7 != 0) goto Lc
        La9:
            long r2 = r14.f17066e
            long r0 = (long) r1
            long r2 = r2 - r0
            r14.f17066e = r2
            return r5
        Lb0:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: bm5.k.t0():long");
    }

    public String toString() {
        long j16 = this.f17066e;
        if (j16 <= ((long) Integer.MAX_VALUE)) {
            return y((int) j16).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.f17066e).toString());
    }

    public String u(long j16, Charset charset) throws EOFException {
        kotlin.jvm.internal.o.g(charset, "charset");
        if (!(j16 >= 0 && j16 <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(("byteCount: " + j16).toString());
        }
        if (this.f17066e < j16) {
            throw new EOFException();
        }
        if (j16 == 0) {
            return "";
        }
        c0 c0Var = this.f17065d;
        kotlin.jvm.internal.o.d(c0Var);
        int i16 = c0Var.f17030b;
        if (i16 + j16 > c0Var.f17031c) {
            return new String(k(j16), charset);
        }
        int i17 = (int) j16;
        String str = new String(c0Var.f17029a, i16, i17, charset);
        int i18 = c0Var.f17030b + i17;
        c0Var.f17030b = i18;
        this.f17066e -= j16;
        if (i18 == c0Var.f17031c) {
            this.f17065d = c0Var.a();
            d0.a(c0Var);
        }
        return str;
    }

    @Override // bm5.m
    public boolean u1() {
        return this.f17066e == 0;
    }

    public String v() {
        return u(this.f17066e, wk5.c.f393260a);
    }

    @Override // bm5.l
    public l v0() {
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x00ad A[EDGE_INSN: B:105:0x00ad->B:95:0x00ad BREAK  A[LOOP:0: B:62:0x000e->B:107:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00a9  */
    @Override // bm5.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long v1() throws java.io.EOFException {
        /*
            r15 = this;
            long r0 = r15.f17066e
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lb8
            r0 = 0
            r4 = -7
            r1 = r0
            r6 = r1
            r7 = r6
        Le:
            bm5.c0 r8 = r15.f17065d
            kotlin.jvm.internal.o.d(r8)
            int r9 = r8.f17030b
            int r10 = r8.f17031c
        L17:
            if (r9 >= r10) goto L99
            byte[] r11 = r8.f17029a
            r11 = r11[r9]
            r12 = 48
            byte r12 = (byte) r12
            if (r11 < r12) goto L60
            r13 = 57
            byte r13 = (byte) r13
            if (r11 > r13) goto L60
            int r12 = r12 - r11
            r13 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            int r13 = (r2 > r13 ? 1 : (r2 == r13 ? 0 : -1))
            if (r13 < 0) goto L3f
            if (r13 != 0) goto L39
            long r13 = (long) r12
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r13 >= 0) goto L39
            goto L3f
        L39:
            r13 = 10
            long r2 = r2 * r13
            long r11 = (long) r12
            long r2 = r2 + r11
            goto L6c
        L3f:
            bm5.k r0 = new bm5.k
            r0.<init>()
            bm5.k r0 = r0.x(r2)
            r0.E(r11)
            if (r6 != 0) goto L50
            r0.readByte()
        L50:
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.String r0 = r0.v()
            java.lang.String r2 = "Number too large: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        L60:
            r12 = 45
            byte r12 = (byte) r12
            r13 = 1
            if (r11 != r12) goto L71
            if (r1 != 0) goto L71
            r11 = 1
            long r4 = r4 - r11
            r6 = r13
        L6c:
            int r9 = r9 + 1
            int r1 = r1 + 1
            goto L17
        L71:
            if (r1 == 0) goto L75
            r7 = r13
            goto L99
        L75:
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            r2 = 2
            char[] r2 = new char[r2]
            char[] r3 = cm5.b.f25375a
            int r4 = r11 >> 4
            r4 = r4 & 15
            char r4 = r3[r4]
            r2[r0] = r4
            r0 = r11 & 15
            char r0 = r3[r0]
            r2[r13] = r0
            java.lang.String r0 = new java.lang.String
            r0.<init>(r2)
            java.lang.String r2 = "Expected leading [0-9] or '-' character but was 0x"
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        L99:
            if (r9 != r10) goto La5
            bm5.c0 r9 = r8.a()
            r15.f17065d = r9
            bm5.d0.a(r8)
            goto La7
        La5:
            r8.f17030b = r9
        La7:
            if (r7 != 0) goto Lad
            bm5.c0 r8 = r15.f17065d
            if (r8 != 0) goto Le
        Lad:
            long r4 = r15.f17066e
            long r0 = (long) r1
            long r4 = r4 - r0
            r15.f17066e = r4
            if (r6 == 0) goto Lb6
            goto Lb7
        Lb6:
            long r2 = -r2
        Lb7:
            return r2
        Lb8:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: bm5.k.v1():long");
    }

    @Override // bm5.l
    public /* bridge */ /* synthetic */ l write(byte[] bArr) {
        B(bArr);
        return this;
    }

    public final o y(int i16) {
        if (i16 == 0) {
            return o.f17067g;
        }
        b.b(this.f17066e, 0L, i16);
        c0 c0Var = this.f17065d;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        while (i18 < i16) {
            kotlin.jvm.internal.o.d(c0Var);
            int i26 = c0Var.f17031c;
            int i27 = c0Var.f17030b;
            if (i26 == i27) {
                throw new AssertionError("s.limit == s.pos");
            }
            i18 += i26 - i27;
            i19++;
            c0Var = c0Var.f17034f;
        }
        byte[][] bArr = new byte[i19][];
        int[] iArr = new int[i19 * 2];
        c0 c0Var2 = this.f17065d;
        int i28 = 0;
        while (i17 < i16) {
            kotlin.jvm.internal.o.d(c0Var2);
            bArr[i28] = c0Var2.f17029a;
            i17 += c0Var2.f17031c - c0Var2.f17030b;
            iArr[i28] = Math.min(i17, i16);
            iArr[i28 + i19] = c0Var2.f17030b;
            c0Var2.f17032d = true;
            i28++;
            c0Var2 = c0Var2.f17034f;
        }
        return new e0(bArr, iArr);
    }

    @Override // bm5.m
    public void y1(k sink, long j16) throws EOFException {
        kotlin.jvm.internal.o.g(sink, "sink");
        long j17 = this.f17066e;
        if (j17 >= j16) {
            sink.C1(this, j16);
        } else {
            sink.C1(this, j17);
            throw new EOFException();
        }
    }

    public final c0 z(int i16) {
        if (!(i16 >= 1 && i16 <= 8192)) {
            throw new IllegalArgumentException("unexpected capacity".toString());
        }
        c0 c0Var = this.f17065d;
        if (c0Var == null) {
            c0 c0VarB = d0.b();
            this.f17065d = c0VarB;
            c0VarB.f17035g = c0VarB;
            c0VarB.f17034f = c0VarB;
            return c0VarB;
        }
        kotlin.jvm.internal.o.d(c0Var);
        c0 c0Var2 = c0Var.f17035g;
        kotlin.jvm.internal.o.d(c0Var2);
        if (c0Var2.f17031c + i16 <= 8192 && c0Var2.f17033e) {
            return c0Var2;
        }
        c0 c0VarB2 = d0.b();
        c0Var2.b(c0VarB2);
        return c0VarB2;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer source) {
        kotlin.jvm.internal.o.g(source, "source");
        int iRemaining = source.remaining();
        int i16 = iRemaining;
        while (i16 > 0) {
            c0 c0VarZ = z(1);
            int iMin = Math.min(i16, 8192 - c0VarZ.f17031c);
            source.get(c0VarZ.f17029a, c0VarZ.f17031c, iMin);
            i16 -= iMin;
            c0VarZ.f17031c += iMin;
        }
        this.f17066e += iRemaining;
        return iRemaining;
    }
}
