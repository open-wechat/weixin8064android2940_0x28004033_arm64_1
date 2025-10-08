package g1;

import w2.n1;

/* loaded from: classes12.dex */
public final class u {

    /* renamed from: a */
    public static final /* synthetic */ u f234882a = new u();

    /* renamed from: b */
    public static final v f234883b;

    /* renamed from: c */
    public static final v f234884c;

    static {
        new p();
        f234883b = new n();
        f234884c = new t();
        new r();
        new o();
    }

    public static final long a(u uVar, w2.k1 k1Var, long j16, di5.l lVar) {
        uVar.getClass();
        if (k1Var.f388562a.f388551a.length() == 0) {
            return w2.m1.f388578b;
        }
        int iE = wk5.n0.E(k1Var.f388562a.f388551a);
        int i16 = w2.m1.f388579c;
        long j17 = ((w2.m1) lVar.invoke(Integer.valueOf(ji5.p.f((int) (j16 >> 32), 0, iE)))).f388580a;
        long j18 = ((w2.m1) lVar.invoke(Integer.valueOf(ji5.p.f(w2.m1.c(j16), 0, iE)))).f388580a;
        return n1.a(w2.m1.g(j16) ? w2.m1.c(j17) : (int) (j17 >> 32), w2.m1.g(j16) ? (int) (j18 >> 32) : w2.m1.c(j18));
    }
}
