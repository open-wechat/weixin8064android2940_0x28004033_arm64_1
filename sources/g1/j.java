package g1;

import f1.a3;
import java.text.BreakIterator;
import w2.n1;

/* loaded from: classes12.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public final w2.d f234846a;

    /* renamed from: b, reason: collision with root package name */
    public final long f234847b;

    /* renamed from: c, reason: collision with root package name */
    public final w2.k1 f234848c;

    /* renamed from: d, reason: collision with root package name */
    public final c3.v f234849d;

    /* renamed from: e, reason: collision with root package name */
    public final i1 f234850e;

    /* renamed from: f, reason: collision with root package name */
    public long f234851f;

    /* renamed from: g, reason: collision with root package name */
    public final w2.d f234852g;

    public j(w2.d dVar, long j16, w2.k1 k1Var, c3.v vVar, i1 i1Var, kotlin.jvm.internal.i iVar) {
        this.f234846a = dVar;
        this.f234847b = j16;
        this.f234848c = k1Var;
        this.f234849d = vVar;
        this.f234850e = i1Var;
        this.f234851f = j16;
        this.f234852g = dVar;
    }

    public final Integer a() {
        w2.k1 k1Var = this.f234848c;
        if (k1Var == null) {
            return null;
        }
        int iE = w2.m1.e(this.f234851f);
        c3.v vVar = this.f234849d;
        ((c3.t) vVar).getClass();
        int iE2 = k1Var.e(k1Var.f(iE), true);
        ((c3.t) vVar).getClass();
        return Integer.valueOf(iE2);
    }

    public final Integer b() {
        w2.k1 k1Var = this.f234848c;
        if (k1Var == null) {
            return null;
        }
        int iF = w2.m1.f(this.f234851f);
        c3.v vVar = this.f234849d;
        ((c3.t) vVar).getClass();
        int iJ = k1Var.j(k1Var.f(iF));
        ((c3.t) vVar).getClass();
        return Integer.valueOf(iJ);
    }

    public final int c(w2.k1 k1Var, int i16) {
        w2.d dVar = this.f234846a;
        if (i16 >= dVar.length()) {
            return dVar.length();
        }
        int length = this.f234852g.f388478d.length() - 1;
        if (i16 <= length) {
            length = i16;
        }
        long jN = k1Var.n(length);
        if (w2.m1.c(jN) <= i16) {
            return c(k1Var, i16 + 1);
        }
        int iC = w2.m1.c(jN);
        ((c3.t) this.f234849d).getClass();
        return iC;
    }

    public final int d(w2.k1 k1Var, int i16) {
        if (i16 < 0) {
            return 0;
        }
        int length = this.f234852g.f388478d.length() - 1;
        if (i16 <= length) {
            length = i16;
        }
        int iN = (int) (k1Var.n(length) >> 32);
        if (iN >= i16) {
            return d(k1Var, i16 - 1);
        }
        ((c3.t) this.f234849d).getClass();
        return iN;
    }

    public final boolean e() {
        w2.k1 k1Var = this.f234848c;
        return (k1Var != null ? k1Var.m(w2.m1.c(this.f234851f)) : null) != h3.e.Rtl;
    }

    public final int f(w2.k1 k1Var, int i16) {
        int iC = w2.m1.c(this.f234851f);
        c3.v vVar = this.f234849d;
        ((c3.t) vVar).getClass();
        i1 i1Var = this.f234850e;
        if (i1Var.f234845a == null) {
            i1Var.f234845a = Float.valueOf(k1Var.c(iC).f441013a);
        }
        int iF = k1Var.f(iC) + i16;
        if (iF < 0) {
            return 0;
        }
        if (iF >= k1Var.f388563b.f388516f) {
            return this.f234852g.f388478d.length();
        }
        float fD = k1Var.d(iF) - 1;
        Float f16 = i1Var.f234845a;
        kotlin.jvm.internal.o.d(f16);
        float fFloatValue = f16.floatValue();
        if ((e() && fFloatValue >= k1Var.i(iF)) || (!e() && fFloatValue <= k1Var.h(iF))) {
            return k1Var.e(iF, true);
        }
        int iL = k1Var.l(z1.f.a(f16.floatValue(), fD));
        ((c3.t) vVar).getClass();
        return iL;
    }

    public final j g() {
        this.f234850e.f234845a = null;
        if (this.f234852g.f388478d.length() > 0) {
            if (e()) {
                l();
            } else {
                i();
            }
        }
        return this;
    }

    public final j h() {
        this.f234850e.f234845a = null;
        if (this.f234852g.f388478d.length() > 0) {
            if (e()) {
                n();
            } else {
                k();
            }
        }
        return this;
    }

    public final j i() {
        this.f234850e.f234845a = null;
        w2.d dVar = this.f234852g;
        if (dVar.f388478d.length() > 0) {
            String str = dVar.f388478d;
            int iC = w2.m1.c(this.f234851f);
            kotlin.jvm.internal.o.g(str, "<this>");
            BreakIterator characterInstance = BreakIterator.getCharacterInstance();
            characterInstance.setText(str);
            int iFollowing = characterInstance.following(iC);
            if (iFollowing != -1) {
                w(iFollowing, iFollowing);
            }
        }
        return this;
    }

    public final j j() {
        this.f234850e.f234845a = null;
        w2.d dVar = this.f234852g;
        if (dVar.f388478d.length() > 0) {
            int iA = a3.a(dVar.f388478d, w2.m1.e(this.f234851f));
            w(iA, iA);
        }
        return this;
    }

    public final j k() {
        Integer numValueOf = null;
        this.f234850e.f234845a = null;
        if (this.f234852g.f388478d.length() > 0) {
            w2.k1 k1Var = this.f234848c;
            if (k1Var != null) {
                int iC = w2.m1.c(this.f234851f);
                ((c3.t) this.f234849d).getClass();
                numValueOf = Integer.valueOf(c(k1Var, iC));
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                w(iIntValue, iIntValue);
            }
        }
        return this;
    }

    public final j l() {
        this.f234850e.f234845a = null;
        w2.d dVar = this.f234852g;
        if (dVar.f388478d.length() > 0) {
            String str = dVar.f388478d;
            int iC = w2.m1.c(this.f234851f);
            kotlin.jvm.internal.o.g(str, "<this>");
            BreakIterator characterInstance = BreakIterator.getCharacterInstance();
            characterInstance.setText(str);
            int iPreceding = characterInstance.preceding(iC);
            if (iPreceding != -1) {
                w(iPreceding, iPreceding);
            }
        }
        return this;
    }

    public final j m() {
        this.f234850e.f234845a = null;
        w2.d dVar = this.f234852g;
        int i16 = 0;
        if (dVar.f388478d.length() > 0) {
            int iF = w2.m1.f(this.f234851f);
            String str = dVar.f388478d;
            kotlin.jvm.internal.o.g(str, "<this>");
            int i17 = iF - 1;
            while (true) {
                if (i17 <= 0) {
                    break;
                }
                int i18 = i17 - 1;
                if (str.charAt(i18) == '\n') {
                    i16 = i17;
                    break;
                }
                i17 = i18;
            }
            w(i16, i16);
        }
        return this;
    }

    public final j n() {
        Integer numValueOf = null;
        this.f234850e.f234845a = null;
        if (this.f234852g.f388478d.length() > 0) {
            w2.k1 k1Var = this.f234848c;
            if (k1Var != null) {
                int iC = w2.m1.c(this.f234851f);
                ((c3.t) this.f234849d).getClass();
                numValueOf = Integer.valueOf(d(k1Var, iC));
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                w(iIntValue, iIntValue);
            }
        }
        return this;
    }

    public final j o() {
        this.f234850e.f234845a = null;
        if (this.f234852g.f388478d.length() > 0) {
            if (e()) {
                i();
            } else {
                l();
            }
        }
        return this;
    }

    public final j p() {
        this.f234850e.f234845a = null;
        if (this.f234852g.f388478d.length() > 0) {
            if (e()) {
                k();
            } else {
                n();
            }
        }
        return this;
    }

    public final j q() {
        this.f234850e.f234845a = null;
        w2.d dVar = this.f234852g;
        if (dVar.f388478d.length() > 0) {
            int length = dVar.f388478d.length();
            w(length, length);
        }
        return this;
    }

    public final j r() {
        Integer numA;
        this.f234850e.f234845a = null;
        if ((this.f234852g.f388478d.length() > 0) && (numA = a()) != null) {
            int iIntValue = numA.intValue();
            w(iIntValue, iIntValue);
        }
        return this;
    }

    public final j s() {
        this.f234850e.f234845a = null;
        if (this.f234852g.f388478d.length() > 0) {
            if (e()) {
                u();
            } else {
                r();
            }
        }
        return this;
    }

    public final j t() {
        this.f234850e.f234845a = null;
        if (this.f234852g.f388478d.length() > 0) {
            if (e()) {
                r();
            } else {
                u();
            }
        }
        return this;
    }

    public final j u() {
        Integer numB;
        this.f234850e.f234845a = null;
        if ((this.f234852g.f388478d.length() > 0) && (numB = b()) != null) {
            int iIntValue = numB.intValue();
            w(iIntValue, iIntValue);
        }
        return this;
    }

    public final j v() {
        if (this.f234852g.f388478d.length() > 0) {
            int i16 = w2.m1.f388579c;
            this.f234851f = n1.a((int) (this.f234847b >> 32), w2.m1.c(this.f234851f));
        }
        return this;
    }

    public final void w(int i16, int i17) {
        this.f234851f = n1.a(i16, i17);
    }
}
