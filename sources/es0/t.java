package es0;

import j1.u2;
import o2.j2;

/* loaded from: classes12.dex */
public final class t extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ boolean f223522d;

    /* renamed from: e */
    public final /* synthetic */ u2 f223523e;

    /* renamed from: f */
    public final /* synthetic */ boolean f223524f;

    /* renamed from: g */
    public final /* synthetic */ di5.q f223525g;

    /* renamed from: h */
    public final /* synthetic */ u2 f223526h;

    /* renamed from: i */
    public final /* synthetic */ long f223527i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(boolean z16, u2 u2Var, boolean z17, di5.q qVar, u2 u2Var2, long j16) {
        super(2);
        this.f223522d = z16;
        this.f223523e = u2Var;
        this.f223524f = z17;
        this.f223525g = qVar;
        this.f223526h = u2Var2;
        this.f223527i = j16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j2 j2Var;
        u2 u2Var;
        j2 SubcomposeLayout = (j2) obj;
        long j16 = ((i3.c) obj2).f266494a;
        kotlin.jvm.internal.o.g(SubcomposeLayout, "$this$SubcomposeLayout");
        long jA = i3.c.a(j16, 0, Integer.MAX_VALUE, 0, 0, 13, null);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        d dVar = d.f223371d;
        di5.q qVar = this.f223525g;
        o2.k0 k0Var = (o2.k0) SubcomposeLayout;
        o2.m1 m1VarP = ((o2.q0) ph5.n0.V(k0Var.b(dVar, q1.i.c(190276066, true, new s(qVar))))).p(jA);
        h0Var.f292782d = m1VarP;
        kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
        kotlin.jvm.internal.h0 h0Var3 = new kotlin.jvm.internal.h0();
        boolean z16 = this.f223522d;
        u2 u2Var2 = this.f223526h;
        u2 u2Var3 = this.f223523e;
        if (!z16 || m1VarP.f316012d > i3.c.h(j16)) {
            int iH = (i3.c.h(j16) * 2) / 3;
            j2Var = SubcomposeLayout;
            u2Var3.setValue(new j1(((o2.m1) h0Var.f292782d).f316012d + iH, i3.c.h(j16)));
            int iIntValue = ((o2.m1) h0Var.f292782d).f316012d + ((Number) u2Var2.getValue()).intValue() + iH;
            if (i3.c.h(j16) - iIntValue > 0) {
                h0Var3.f292782d = new oh5.l(((o2.q0) ph5.n0.V(k0Var.b(d.f223372e, q1.i.c(1838416848, true, new p(qVar))))).p(jA), Integer.valueOf(iIntValue));
            }
            if (this.f223524f) {
                u2Var = u2Var2;
                h0Var2.f292782d = ((o2.q0) ph5.n0.V(k0Var.b(d.f223373f, q1.i.c(-1032107069, true, new q(this.f223527i))))).p(i3.c.a(j16, 0, 0, 0, ((o2.m1) h0Var.f292782d).f316013e, 7, null));
            }
            return o2.u0.b(j2Var, i3.c.h(j16), ((o2.m1) h0Var.f292782d).f316013e, null, new r(h0Var, h0Var3, h0Var2, u2Var), 4, null);
        }
        h0Var.f292782d = ((o2.q0) ph5.n0.V(k0Var.b(d.f223372e, q1.i.c(1278574504, true, new o(qVar))))).p(j16);
        u2Var3.setValue(null);
        j2Var = SubcomposeLayout;
        u2Var = u2Var2;
        return o2.u0.b(j2Var, i3.c.h(j16), ((o2.m1) h0Var.f292782d).f316013e, null, new r(h0Var, h0Var3, h0Var2, u2Var), 4, null);
    }
}
