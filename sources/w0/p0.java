package w0;

/* loaded from: classes12.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ j1.u2 f388020d;

    /* renamed from: e */
    public final /* synthetic */ y1.d0 f388021e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(j1.u2 u2Var, y1.d0 d0Var) {
        super(1);
        this.f388020d = u2Var;
        this.f388021e = d0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        u2.o0 semantics = (u2.o0) obj;
        kotlin.jvm.internal.o.g(semantics, "$this$semantics");
        j1.u2 u2Var = this.f388020d;
        boolean zA = v0.a(u2Var);
        u2.l0.f369075d.a(semantics, u2.l0.f369072a[4], Boolean.valueOf(zA));
        u2.k kVar = (u2.k) semantics;
        kVar.g(u2.j.f369065o, new u2.a(null, new o0(this.f388021e, u2Var)));
        return oh5.f0.f319900a;
    }
}
