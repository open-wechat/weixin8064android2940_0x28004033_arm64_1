package bm5;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes14.dex */
public final class e0 extends o {

    /* renamed from: i, reason: collision with root package name */
    public final transient byte[][] f17041i;

    /* renamed from: m, reason: collision with root package name */
    public final transient int[] f17042m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(byte[][] segments, int[] directory) {
        super(o.f17067g.f17071f);
        kotlin.jvm.internal.o.g(segments, "segments");
        kotlin.jvm.internal.o.g(directory, "directory");
        this.f17041i = segments;
        this.f17042m = directory;
    }

    @Override // bm5.o
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (oVar.l() == l() && q(0, oVar, 0, l())) {
                return true;
            }
        }
        return false;
    }

    @Override // bm5.o
    public String h() {
        return new o(w()).h();
    }

    @Override // bm5.o
    public int hashCode() {
        int i16 = this.f17069d;
        if (i16 != 0) {
            return i16;
        }
        byte[][] bArr = this.f17041i;
        int length = bArr.length;
        int i17 = 0;
        int i18 = 1;
        int i19 = 0;
        while (i17 < length) {
            int[] iArr = this.f17042m;
            int i26 = iArr[length + i17];
            int i27 = iArr[i17];
            byte[] bArr2 = bArr[i17];
            int i28 = (i27 - i19) + i26;
            while (i26 < i28) {
                i18 = (i18 * 31) + bArr2[i26];
                i26++;
            }
            i17++;
            i19 = i27;
        }
        this.f17069d = i18;
        return i18;
    }

    @Override // bm5.o
    public o k(String algorithm) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.o.g(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        byte[][] bArr = this.f17041i;
        int length = bArr.length;
        int i16 = 0;
        int i17 = 0;
        while (i16 < length) {
            int[] iArr = this.f17042m;
            int i18 = iArr[length + i16];
            int i19 = iArr[i16];
            messageDigest.update(bArr[i16], i18, i19 - i17);
            i16++;
            i17 = i19;
        }
        byte[] digestBytes = messageDigest.digest();
        kotlin.jvm.internal.o.f(digestBytes, "digestBytes");
        return new o(digestBytes);
    }

    @Override // bm5.o
    public int l() {
        return this.f17042m[this.f17041i.length - 1];
    }

    @Override // bm5.o
    public String m() {
        return new o(w()).m();
    }

    @Override // bm5.o
    public byte[] n() {
        return w();
    }

    @Override // bm5.o
    public byte o(int i16) {
        byte[][] bArr = this.f17041i;
        int length = bArr.length - 1;
        int[] iArr = this.f17042m;
        b.b(iArr[length], i16, 1L);
        int iA = cm5.c.a(this, i16);
        return bArr[iA][(i16 - (iA == 0 ? 0 : iArr[iA - 1])) + iArr[bArr.length + iA]];
    }

    @Override // bm5.o
    public boolean q(int i16, o other, int i17, int i18) {
        kotlin.jvm.internal.o.g(other, "other");
        if (i16 < 0 || i16 > l() - i18) {
            return false;
        }
        int i19 = i18 + i16;
        int iA = cm5.c.a(this, i16);
        while (i16 < i19) {
            int[] iArr = this.f17042m;
            int i26 = iA == 0 ? 0 : iArr[iA - 1];
            int i27 = iArr[iA] - i26;
            byte[][] bArr = this.f17041i;
            int i28 = iArr[bArr.length + iA];
            int iMin = Math.min(i19, i27 + i26) - i16;
            if (!other.r(i17, bArr[iA], i28 + (i16 - i26), iMin)) {
                return false;
            }
            i17 += iMin;
            i16 += iMin;
            iA++;
        }
        return true;
    }

    @Override // bm5.o
    public boolean r(int i16, byte[] other, int i17, int i18) {
        kotlin.jvm.internal.o.g(other, "other");
        if (i16 < 0 || i16 > l() - i18 || i17 < 0 || i17 > other.length - i18) {
            return false;
        }
        int i19 = i18 + i16;
        int iA = cm5.c.a(this, i16);
        while (i16 < i19) {
            int[] iArr = this.f17042m;
            int i26 = iA == 0 ? 0 : iArr[iA - 1];
            int i27 = iArr[iA] - i26;
            byte[][] bArr = this.f17041i;
            int i28 = iArr[bArr.length + iA];
            int iMin = Math.min(i19, i27 + i26) - i16;
            if (!b.a(bArr[iA], i28 + (i16 - i26), other, i17, iMin)) {
                return false;
            }
            i17 += iMin;
            i16 += iMin;
            iA++;
        }
        return true;
    }

    @Override // bm5.o
    public o s() {
        return new o(w()).s();
    }

    @Override // bm5.o
    public String toString() {
        return new o(w()).toString();
    }

    @Override // bm5.o
    public void u(k buffer, int i16, int i17) {
        kotlin.jvm.internal.o.g(buffer, "buffer");
        int i18 = i16 + i17;
        int iA = cm5.c.a(this, i16);
        while (i16 < i18) {
            int[] iArr = this.f17042m;
            int i19 = iA == 0 ? 0 : iArr[iA - 1];
            int i26 = iArr[iA] - i19;
            byte[][] bArr = this.f17041i;
            int i27 = iArr[bArr.length + iA];
            int iMin = Math.min(i18, i26 + i19) - i16;
            int i28 = i27 + (i16 - i19);
            c0 c0Var = new c0(bArr[iA], i28, i28 + iMin, true, false);
            c0 c0Var2 = buffer.f17065d;
            if (c0Var2 == null) {
                c0Var.f17035g = c0Var;
                c0Var.f17034f = c0Var;
                buffer.f17065d = c0Var;
            } else {
                kotlin.jvm.internal.o.d(c0Var2);
                c0 c0Var3 = c0Var2.f17035g;
                kotlin.jvm.internal.o.d(c0Var3);
                c0Var3.b(c0Var);
            }
            i16 += iMin;
            iA++;
        }
        buffer.f17066e += i17;
    }

    public byte[] w() {
        byte[] bArr = new byte[l()];
        byte[][] bArr2 = this.f17041i;
        int length = bArr2.length;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (i16 < length) {
            int[] iArr = this.f17042m;
            int i19 = iArr[length + i16];
            int i26 = iArr[i16];
            int i27 = i26 - i17;
            ph5.v.h(bArr2[i16], bArr, i18, i19, i19 + i27);
            i18 += i27;
            i16++;
            i17 = i26;
        }
        return bArr;
    }
}
