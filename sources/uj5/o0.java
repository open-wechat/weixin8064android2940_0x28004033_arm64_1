package uj5;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes14.dex */
public class o0 extends g {

    /* renamed from: n */
    public static final int[] f373500n;

    /* renamed from: e */
    public final int f373501e;

    /* renamed from: f */
    public final g f373502f;

    /* renamed from: g */
    public final g f373503g;

    /* renamed from: h */
    public final int f373504h;

    /* renamed from: i */
    public final int f373505i;

    /* renamed from: m */
    public int f373506m = 0;

    static {
        ArrayList arrayList = new ArrayList();
        int i16 = 1;
        int i17 = 1;
        while (i16 > 0) {
            arrayList.add(Integer.valueOf(i16));
            int i18 = i17 + i16;
            i17 = i16;
            i16 = i18;
        }
        arrayList.add(Integer.MAX_VALUE);
        f373500n = new int[arrayList.size()];
        int i19 = 0;
        while (true) {
            int[] iArr = f373500n;
            if (i19 >= iArr.length) {
                return;
            }
            iArr[i19] = ((Integer) arrayList.get(i19)).intValue();
            i19++;
        }
    }

    public o0(g gVar, g gVar2) {
        this.f373502f = gVar;
        this.f373503g = gVar2;
        int size = gVar.size();
        this.f373504h = size;
        this.f373501e = size + gVar2.size();
        this.f373505i = Math.max(gVar.j(), gVar2.j()) + 1;
    }

    public boolean equals(Object obj) {
        int iP;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        int size = gVar.size();
        int i16 = this.f373501e;
        if (i16 != size) {
            return false;
        }
        if (i16 == 0) {
            return true;
        }
        if (this.f373506m != 0 && (iP = gVar.p()) != 0 && this.f373506m != iP) {
            return false;
        }
        m0 m0Var = new m0(this, null);
        f0 f0Var = (f0) m0Var.next();
        m0 m0Var2 = new m0(gVar, null);
        f0 f0Var2 = (f0) m0Var2.next();
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        while (true) {
            int length = f0Var.f373451e.length - i17;
            int length2 = f0Var2.f373451e.length - i18;
            int iMin = Math.min(length, length2);
            if (!(i17 == 0 ? f0Var.s(f0Var2, i18, iMin) : f0Var2.s(f0Var, i17, iMin))) {
                return false;
            }
            i19 += iMin;
            if (i19 >= i16) {
                if (i19 == i16) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == length) {
                f0Var = (f0) m0Var.next();
                i17 = 0;
            } else {
                i17 += iMin;
            }
            if (iMin == length2) {
                f0Var2 = (f0) m0Var2.next();
                i18 = 0;
            } else {
                i18 += iMin;
            }
        }
    }

    @Override // uj5.g
    public void h(byte[] bArr, int i16, int i17, int i18) {
        int i19 = i16 + i18;
        g gVar = this.f373502f;
        int i26 = this.f373504h;
        if (i19 <= i26) {
            gVar.h(bArr, i16, i17, i18);
            return;
        }
        g gVar2 = this.f373503g;
        if (i16 >= i26) {
            gVar2.h(bArr, i16 - i26, i17, i18);
            return;
        }
        int i27 = i26 - i16;
        gVar.h(bArr, i16, i17, i27);
        gVar2.h(bArr, 0, i17 + i27, i18 - i27);
    }

    public int hashCode() {
        int iN = this.f373506m;
        if (iN == 0) {
            int i16 = this.f373501e;
            iN = n(i16, 0, i16);
            if (iN == 0) {
                iN = 1;
            }
            this.f373506m = iN;
        }
        return iN;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new n0(this, null);
    }

    @Override // uj5.g
    public int j() {
        return this.f373505i;
    }

    @Override // uj5.g
    public boolean k() {
        return this.f373501e >= f373500n[this.f373505i];
    }

    @Override // uj5.g
    public boolean l() {
        int iO = this.f373502f.o(0, 0, this.f373504h);
        g gVar = this.f373503g;
        return gVar.o(iO, 0, gVar.size()) == 0;
    }

    @Override // uj5.g
    public int n(int i16, int i17, int i18) {
        int i19 = i17 + i18;
        g gVar = this.f373502f;
        int i26 = this.f373504h;
        if (i19 <= i26) {
            return gVar.n(i16, i17, i18);
        }
        g gVar2 = this.f373503g;
        if (i17 >= i26) {
            return gVar2.n(i16, i17 - i26, i18);
        }
        int i27 = i26 - i17;
        return gVar2.n(gVar.n(i16, i17, i27), 0, i18 - i27);
    }

    @Override // uj5.g
    public int o(int i16, int i17, int i18) {
        int i19 = i17 + i18;
        g gVar = this.f373502f;
        int i26 = this.f373504h;
        if (i19 <= i26) {
            return gVar.o(i16, i17, i18);
        }
        g gVar2 = this.f373503g;
        if (i17 >= i26) {
            return gVar2.o(i16, i17 - i26, i18);
        }
        int i27 = i26 - i17;
        return gVar2.o(gVar.o(i16, i17, i27), 0, i18 - i27);
    }

    @Override // uj5.g
    public int p() {
        return this.f373506m;
    }

    @Override // uj5.g
    public String q(String str) {
        byte[] bArr;
        int size = size();
        if (size == 0) {
            bArr = y.f373539a;
        } else {
            byte[] bArr2 = new byte[size];
            h(bArr2, 0, 0, size);
            bArr = bArr2;
        }
        return new String(bArr, str);
    }

    @Override // uj5.g
    public void r(OutputStream outputStream, int i16, int i17) {
        int i18 = i16 + i17;
        g gVar = this.f373502f;
        int i19 = this.f373504h;
        if (i18 <= i19) {
            gVar.r(outputStream, i16, i17);
            return;
        }
        g gVar2 = this.f373503g;
        if (i16 >= i19) {
            gVar2.r(outputStream, i16 - i19, i17);
            return;
        }
        int i26 = i19 - i16;
        gVar.r(outputStream, i16, i26);
        gVar2.r(outputStream, 0, i17 - i26);
    }

    @Override // uj5.g
    public int size() {
        return this.f373501e;
    }
}
