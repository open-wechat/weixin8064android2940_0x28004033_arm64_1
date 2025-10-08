package androidx.compose.ui.platform;

/* loaded from: classes12.dex */
public final class d extends b {

    /* renamed from: d, reason: collision with root package name */
    public static d f6215d;

    /* renamed from: c, reason: collision with root package name */
    public w2.k1 f6216c;

    public d(kotlin.jvm.internal.i iVar) {
    }

    @Override // androidx.compose.ui.platform.g
    public int[] a(int i16) {
        int iF;
        if (d().length() <= 0 || i16 >= d().length()) {
            return null;
        }
        h3.e eVar = h3.e.Rtl;
        if (i16 < 0) {
            w2.k1 k1Var = this.f6216c;
            if (k1Var == null) {
                kotlin.jvm.internal.o.o("layoutResult");
                throw null;
            }
            iF = k1Var.f(0);
        } else {
            w2.k1 k1Var2 = this.f6216c;
            if (k1Var2 == null) {
                kotlin.jvm.internal.o.o("layoutResult");
                throw null;
            }
            int iF2 = k1Var2.f(i16);
            iF = e(iF2, eVar) == i16 ? iF2 : iF2 + 1;
        }
        w2.k1 k1Var3 = this.f6216c;
        if (k1Var3 == null) {
            kotlin.jvm.internal.o.o("layoutResult");
            throw null;
        }
        if (iF >= k1Var3.f388563b.f388516f) {
            return null;
        }
        return c(e(iF, eVar), e(iF, h3.e.Ltr) + 1);
    }

    @Override // androidx.compose.ui.platform.g
    public int[] b(int i16) {
        int iF;
        if (d().length() <= 0 || i16 <= 0) {
            return null;
        }
        int length = d().length();
        h3.e eVar = h3.e.Ltr;
        if (i16 > length) {
            w2.k1 k1Var = this.f6216c;
            if (k1Var == null) {
                kotlin.jvm.internal.o.o("layoutResult");
                throw null;
            }
            iF = k1Var.f(d().length());
        } else {
            w2.k1 k1Var2 = this.f6216c;
            if (k1Var2 == null) {
                kotlin.jvm.internal.o.o("layoutResult");
                throw null;
            }
            int iF2 = k1Var2.f(i16);
            iF = e(iF2, eVar) + 1 == i16 ? iF2 : iF2 - 1;
        }
        if (iF < 0) {
            return null;
        }
        return c(e(iF, h3.e.Rtl), e(iF, eVar) + 1);
    }

    public final int e(int i16, h3.e eVar) {
        w2.k1 k1Var = this.f6216c;
        if (k1Var == null) {
            kotlin.jvm.internal.o.o("layoutResult");
            throw null;
        }
        int iJ = k1Var.j(i16);
        w2.k1 k1Var2 = this.f6216c;
        if (k1Var2 == null) {
            kotlin.jvm.internal.o.o("layoutResult");
            throw null;
        }
        if (eVar != k1Var2.m(iJ)) {
            w2.k1 k1Var3 = this.f6216c;
            if (k1Var3 != null) {
                return k1Var3.j(i16);
            }
            kotlin.jvm.internal.o.o("layoutResult");
            throw null;
        }
        if (this.f6216c != null) {
            return r6.e(i16, false) - 1;
        }
        kotlin.jvm.internal.o.o("layoutResult");
        throw null;
    }
}
