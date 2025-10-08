package androidx.compose.ui.platform;

import android.graphics.Rect;

/* loaded from: classes12.dex */
public final class e extends b {

    /* renamed from: e, reason: collision with root package name */
    public static e f6223e;

    /* renamed from: c, reason: collision with root package name */
    public w2.k1 f6224c;

    /* renamed from: d, reason: collision with root package name */
    public u2.x f6225d;

    public e(kotlin.jvm.internal.i iVar) {
        new Rect();
    }

    @Override // androidx.compose.ui.platform.g
    public int[] a(int i16) {
        int iG;
        if (d().length() <= 0 || i16 >= d().length()) {
            return null;
        }
        try {
            u2.x xVar = this.f6225d;
            if (xVar == null) {
                kotlin.jvm.internal.o.o("node");
                throw null;
            }
            z1.g gVarD = xVar.d();
            int iB = fi5.d.b(gVarD.f441016d - gVarD.f441014b);
            if (i16 <= 0) {
                i16 = 0;
            }
            w2.k1 k1Var = this.f6224c;
            if (k1Var == null) {
                kotlin.jvm.internal.o.o("layoutResult");
                throw null;
            }
            int iF = k1Var.f(i16);
            w2.k1 k1Var2 = this.f6224c;
            if (k1Var2 == null) {
                kotlin.jvm.internal.o.o("layoutResult");
                throw null;
            }
            float fK = k1Var2.k(iF) + iB;
            w2.k1 k1Var3 = this.f6224c;
            if (k1Var3 == null) {
                kotlin.jvm.internal.o.o("layoutResult");
                throw null;
            }
            if (k1Var3 == null) {
                kotlin.jvm.internal.o.o("layoutResult");
                throw null;
            }
            if (fK < k1Var3.k(k1Var3.f388563b.f388516f - 1)) {
                w2.k1 k1Var4 = this.f6224c;
                if (k1Var4 == null) {
                    kotlin.jvm.internal.o.o("layoutResult");
                    throw null;
                }
                iG = k1Var4.g(fK);
            } else {
                w2.k1 k1Var5 = this.f6224c;
                if (k1Var5 == null) {
                    kotlin.jvm.internal.o.o("layoutResult");
                    throw null;
                }
                iG = k1Var5.f388563b.f388516f;
            }
            return c(i16, e(iG - 1, h3.e.Ltr) + 1);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    @Override // androidx.compose.ui.platform.g
    public int[] b(int i16) {
        int iG;
        if (d().length() <= 0 || i16 <= 0) {
            return null;
        }
        try {
            u2.x xVar = this.f6225d;
            if (xVar == null) {
                kotlin.jvm.internal.o.o("node");
                throw null;
            }
            z1.g gVarD = xVar.d();
            int iB = fi5.d.b(gVarD.f441016d - gVarD.f441014b);
            int length = d().length();
            if (length <= i16) {
                i16 = length;
            }
            w2.k1 k1Var = this.f6224c;
            if (k1Var == null) {
                kotlin.jvm.internal.o.o("layoutResult");
                throw null;
            }
            int iF = k1Var.f(i16);
            w2.k1 k1Var2 = this.f6224c;
            if (k1Var2 == null) {
                kotlin.jvm.internal.o.o("layoutResult");
                throw null;
            }
            float fK = k1Var2.k(iF) - iB;
            if (fK > 0.0f) {
                w2.k1 k1Var3 = this.f6224c;
                if (k1Var3 == null) {
                    kotlin.jvm.internal.o.o("layoutResult");
                    throw null;
                }
                iG = k1Var3.g(fK);
            } else {
                iG = 0;
            }
            if (i16 == d().length() && iG < iF) {
                iG++;
            }
            return c(e(iG, h3.e.Rtl), i16);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public final int e(int i16, h3.e eVar) {
        w2.k1 k1Var = this.f6224c;
        if (k1Var == null) {
            kotlin.jvm.internal.o.o("layoutResult");
            throw null;
        }
        int iJ = k1Var.j(i16);
        w2.k1 k1Var2 = this.f6224c;
        if (k1Var2 == null) {
            kotlin.jvm.internal.o.o("layoutResult");
            throw null;
        }
        if (eVar != k1Var2.m(iJ)) {
            w2.k1 k1Var3 = this.f6224c;
            if (k1Var3 != null) {
                return k1Var3.j(i16);
            }
            kotlin.jvm.internal.o.o("layoutResult");
            throw null;
        }
        if (this.f6224c != null) {
            return r6.e(i16, false) - 1;
        }
        kotlin.jvm.internal.o.o("layoutResult");
        throw null;
    }
}
