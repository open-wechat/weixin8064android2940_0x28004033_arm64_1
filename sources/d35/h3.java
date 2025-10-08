package d35;

/* loaded from: classes.dex */
public final class h3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l3 f207876d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(l3 l3Var) {
        super(1);
        this.f207876d = l3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.g0 g0Var;
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof x25.f0)) {
            x25.f0 f0Var = (x25.f0) dVar;
            l3 l3Var = this.f207876d;
            if (l3Var.getIntent().getBooleanExtra("KEY_NEED_SEAR_HEADER", true)) {
                ft4.e eVar = f0Var.f233568a;
                if (eVar != null) {
                    g0Var = (x25.g0) eVar;
                } else {
                    g0Var = new x25.g0();
                    f0Var.f233568a = g0Var;
                }
                g0Var.f419590a[0] = new g3(l3Var);
            }
        }
        return oh5.f0.f319900a;
    }
}
