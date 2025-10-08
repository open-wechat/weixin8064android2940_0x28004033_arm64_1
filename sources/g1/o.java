package g1;

import w2.n1;

/* loaded from: classes12.dex */
public final class o implements v {
    @Override // g1.v
    public long a(w2.k1 textLayoutResult, long j16, int i16, boolean z16, w2.m1 m1Var) {
        int iC;
        int iC2;
        kotlin.jvm.internal.o.g(textLayoutResult, "textLayoutResult");
        if (m1Var == null) {
            return u.a(u.f234882a, textLayoutResult, j16, new s(textLayoutResult));
        }
        boolean zB = w2.m1.b(j16);
        long j17 = m1Var.f388580a;
        if (zB) {
            return w.a((int) (j16 >> 32), wk5.n0.E(textLayoutResult.f388562a.f388551a), z16, w2.m1.g(j17));
        }
        if (z16) {
            iC2 = c(textLayoutResult, (int) (j16 >> 32), i16, (int) (j17 >> 32), w2.m1.c(j16), true, w2.m1.g(j16));
            iC = w2.m1.c(j16);
        } else {
            int i17 = (int) (j16 >> 32);
            iC = c(textLayoutResult, w2.m1.c(j16), i16, w2.m1.c(j17), i17, false, w2.m1.g(j16));
            iC2 = i17;
        }
        return n1.a(iC2, iC);
    }

    public final int b(w2.k1 k1Var, int i16, int i17, int i18, boolean z16, boolean z17) {
        long jN = k1Var.n(i16);
        int iJ = (int) (jN >> 32);
        if (k1Var.f(iJ) != i17) {
            iJ = k1Var.j(i17);
        }
        int iC = k1Var.f(w2.m1.c(jN)) == i17 ? w2.m1.c(jN) : k1Var.e(i17, false);
        if (iJ == i18) {
            return iC;
        }
        if (iC == i18) {
            return iJ;
        }
        int i19 = (iJ + iC) / 2;
        if (z16 ^ z17) {
            if (i16 <= i19) {
                return iJ;
            }
        } else if (i16 < i19) {
            return iJ;
        }
        return iC;
    }

    public final int c(w2.k1 k1Var, int i16, int i17, int i18, int i19, boolean z16, boolean z17) {
        if (i16 == i17) {
            return i18;
        }
        int iF = k1Var.f(i16);
        if (iF != k1Var.f(i18)) {
            return b(k1Var, i16, iF, i19, z16, z17);
        }
        if (!(i17 == -1 || (i16 != i17 && (!(z16 ^ z17) ? i16 <= i17 : i16 >= i17)))) {
            return i16;
        }
        long jN = k1Var.n(i18);
        return !(i18 == ((int) (jN >> 32)) || i18 == w2.m1.c(jN)) ? i16 : b(k1Var, i16, iF, i19, z16, z17);
    }
}
