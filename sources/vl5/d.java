package vl5;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes14.dex */
public final class d {

    /* renamed from: b, reason: collision with root package name */
    public final bm5.m f384443b;

    /* renamed from: c, reason: collision with root package name */
    public final int f384444c;

    /* renamed from: d, reason: collision with root package name */
    public int f384445d;

    /* renamed from: a, reason: collision with root package name */
    public final List f384442a = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public c[] f384446e = new c[8];

    /* renamed from: f, reason: collision with root package name */
    public int f384447f = 7;

    /* renamed from: g, reason: collision with root package name */
    public int f384448g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f384449h = 0;

    public d(int i16, bm5.h0 h0Var) {
        this.f384444c = i16;
        this.f384445d = i16;
        this.f384443b = bm5.v.b(h0Var);
    }

    public final int a(int i16) {
        int i17;
        int i18 = 0;
        if (i16 > 0) {
            int length = this.f384446e.length;
            while (true) {
                length--;
                i17 = this.f384447f;
                if (length < i17 || i16 <= 0) {
                    break;
                }
                int i19 = this.f384446e[length].f384436c;
                i16 -= i19;
                this.f384449h -= i19;
                this.f384448g--;
                i18++;
            }
            c[] cVarArr = this.f384446e;
            System.arraycopy(cVarArr, i17 + 1, cVarArr, i17 + 1 + i18, this.f384448g);
            this.f384447f += i18;
        }
        return i18;
    }

    public final bm5.o b(int i16) throws IOException {
        if (i16 >= 0 && i16 <= f.f384468a.length - 1) {
            return f.f384468a[i16].f384434a;
        }
        int length = this.f384447f + 1 + (i16 - f.f384468a.length);
        if (length >= 0) {
            c[] cVarArr = this.f384446e;
            if (length < cVarArr.length) {
                return cVarArr[length].f384434a;
            }
        }
        throw new IOException("Header index too large " + (i16 + 1));
    }

    public final void c(int i16, c cVar) {
        ((ArrayList) this.f384442a).add(cVar);
        int i17 = cVar.f384436c;
        if (i16 != -1) {
            i17 -= this.f384446e[(this.f384447f + 1) + i16].f384436c;
        }
        int i18 = this.f384445d;
        if (i17 > i18) {
            Arrays.fill(this.f384446e, (Object) null);
            this.f384447f = this.f384446e.length - 1;
            this.f384448g = 0;
            this.f384449h = 0;
            return;
        }
        int iA = a((this.f384449h + i17) - i18);
        if (i16 == -1) {
            int i19 = this.f384448g + 1;
            c[] cVarArr = this.f384446e;
            if (i19 > cVarArr.length) {
                c[] cVarArr2 = new c[cVarArr.length * 2];
                System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                this.f384447f = this.f384446e.length - 1;
                this.f384446e = cVarArr2;
            }
            int i26 = this.f384447f;
            this.f384447f = i26 - 1;
            this.f384446e[i26] = cVar;
            this.f384448g++;
        } else {
            this.f384446e[i16 + this.f384447f + 1 + i16 + iA] = cVar;
        }
        this.f384449h += i17;
    }

    public bm5.o d() {
        int i16;
        bm5.m mVar = this.f384443b;
        int i17 = ((bm5.b0) mVar).readByte() & 255;
        boolean z16 = (i17 & 128) == 128;
        int iE = e(i17, 127);
        if (!z16) {
            return ((bm5.b0) mVar).G(iE);
        }
        j0 j0Var = j0.f384511d;
        long j16 = iE;
        bm5.b0 b0Var = (bm5.b0) mVar;
        b0Var.d1(j16);
        byte[] bArrK = b0Var.f17026d.k(j16);
        j0Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        i0 i0Var = j0Var.f384512a;
        i0 i0Var2 = i0Var;
        int i18 = 0;
        int i19 = 0;
        for (byte b16 : bArrK) {
            i18 = (i18 << 8) | (b16 & 255);
            i19 += 8;
            while (i19 >= 8) {
                int i26 = i19 - 8;
                i0Var2 = i0Var2.f384503a[(i18 >>> i26) & 255];
                if (i0Var2.f384503a == null) {
                    byteArrayOutputStream.write(i0Var2.f384504b);
                    i19 -= i0Var2.f384505c;
                    i0Var2 = i0Var;
                } else {
                    i19 = i26;
                }
            }
        }
        while (i19 > 0) {
            i0 i0Var3 = i0Var2.f384503a[(i18 << (8 - i19)) & 255];
            if (i0Var3.f384503a != null || (i16 = i0Var3.f384505c) > i19) {
                break;
            }
            byteArrayOutputStream.write(i0Var3.f384504b);
            i19 -= i16;
            i0Var2 = i0Var;
        }
        return bm5.o.p(byteArrayOutputStream.toByteArray());
    }

    public int e(int i16, int i17) {
        int i18 = i16 & i17;
        if (i18 < i17) {
            return i18;
        }
        int i19 = 0;
        while (true) {
            int i26 = ((bm5.b0) this.f384443b).readByte() & 255;
            if ((i26 & 128) == 0) {
                return i17 + (i26 << i19);
            }
            i17 += (i26 & 127) << i19;
            i19 += 7;
        }
    }
}
