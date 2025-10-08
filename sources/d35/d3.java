package d35;

/* loaded from: classes.dex */
public final class d3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f3 f207846d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(f3 f3Var) {
        super(1);
        this.f207846d = f3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ft4.e eVar;
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        x25.f0 f0Var = (x25.f0) state.a(x25.f0.class);
        f3 f3Var = this.f207846d;
        if (f0Var != null) {
            f3Var.K3().l().setVisibility(0);
            f3Var.K3().l().setOnScrollBarTouchListener(new a3(f3Var));
            f3Var.K3().m().setVisibility(8);
            f3Var.K3().m().setOnScrollBarTouchListener(new b3(f3Var));
        }
        x25.w wVar = (x25.w) state.a(x25.w.class);
        if (wVar != null) {
            if (!wk5.n0.K(wVar.f419654c)) {
                ft4.e eVar2 = wVar.f233568a;
                if (eVar2 == null || !(eVar2 instanceof x25.x)) {
                    eVar2 = null;
                } else if (((x25.x) eVar2).f419660d) {
                    f3Var.K3().m().setVisibility(0);
                } else {
                    f3Var.K3().m().setVisibility(8);
                }
                if (((x25.x) eVar2) == null) {
                    f3Var.K3().m().setVisibility(8);
                }
                f3Var.K3().l().setVisibility(8);
            } else {
                f3Var.K3().m().setVisibility(8);
                f3Var.K3().l().setVisibility(0);
            }
        }
        x25.r0 r0Var = (x25.r0) state.a(x25.r0.class);
        if (r0Var != null && (eVar = r0Var.f233568a) != null && (eVar instanceof x25.u0)) {
            if (((x25.u0) eVar).f419649b == x25.s0.f419636d) {
                s25.j jVar = r0Var.f419632b;
                jVar.getClass();
                if (jVar.f351532h.d(jVar)) {
                    f3Var.K3().m().setVisibility(8);
                    f3Var.K3().l().setVisibility(0);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
