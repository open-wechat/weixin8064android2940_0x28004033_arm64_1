package th1;

/* loaded from: classes7.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ b1 f364563d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(b1 b1Var) {
        super(1);
        this.f364563d = b1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        b2 state = (b2) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        b1 b1Var = this.f364563d;
        if (dVar != null && (dVar instanceof g2)) {
            b1.I3(b1Var, state);
        }
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof f2)) {
            b1.I3(b1Var, state);
        }
        return oh5.f0.f319900a;
    }
}
