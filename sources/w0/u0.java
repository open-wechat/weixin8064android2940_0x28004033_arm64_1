package w0;

/* loaded from: classes12.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ kotlinx.coroutines.x0 f388056d;

    /* renamed from: e */
    public final /* synthetic */ j1.u2 f388057e;

    /* renamed from: f */
    public final /* synthetic */ c1.f f388058f;

    /* renamed from: g */
    public final /* synthetic */ j1.u2 f388059g;

    /* renamed from: h */
    public final /* synthetic */ j1.u2 f388060h;

    /* renamed from: i */
    public final /* synthetic */ y0.o f388061i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(kotlinx.coroutines.x0 x0Var, j1.u2 u2Var, c1.f fVar, j1.u2 u2Var2, j1.u2 u2Var3, y0.o oVar) {
        super(1);
        this.f388056d = x0Var;
        this.f388057e = u2Var;
        this.f388058f = fVar;
        this.f388059g = u2Var2;
        this.f388060h = u2Var3;
        this.f388061i = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        y1.i0 it = (y1.i0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Boolean boolValueOf = Boolean.valueOf(((y1.j0) it).i());
        j1.u2 u2Var = this.f388057e;
        u2Var.setValue(boolValueOf);
        boolean zA = v0.a(u2Var);
        y0.o oVar = this.f388061i;
        j1.u2 u2Var2 = this.f388060h;
        if (zA) {
            kotlinx.coroutines.l.d(this.f388056d, null, kotlinx.coroutines.z0.UNDISPATCHED, new r0(this.f388058f, this.f388059g, null), 1, null);
            kotlinx.coroutines.l.d(this.f388056d, null, null, new s0(u2Var2, oVar, null), 3, null);
        } else {
            kotlinx.coroutines.l.d(this.f388056d, null, null, new t0(u2Var2, oVar, null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}
