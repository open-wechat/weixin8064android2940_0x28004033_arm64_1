package d35;

/* loaded from: classes.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ n1 f207910d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(n1 n1Var) {
        super(1);
        this.f207910d = n1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof x25.f0)) {
            n1 n1Var = this.f207910d;
            ((hl.i1) ((oh5.n) n1Var.f207931d).getValue()).e().setOnClickListener(new k1(n1Var, state));
        }
        return oh5.f0.f319900a;
    }
}
