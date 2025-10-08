package b35;

/* loaded from: classes.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ a0 f11821d;

    /* renamed from: e */
    public final /* synthetic */ boolean f11822e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(a0 a0Var, boolean z16) {
        super(1);
        this.f11821d = a0Var;
        this.f11822e = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        a0 a0Var = this.f11821d;
        boolean z16 = this.f11822e;
        if (dVar != null && (dVar instanceof x25.f0)) {
            a0.J3(a0Var, state);
            if (z16) {
                a0.I3(a0Var, state);
            }
        }
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof x25.r0)) {
            if (((x25.r0) dVar2).f419632b.f351529e == s25.j.S) {
                a0.J3(a0Var, state);
            }
            if (z16) {
                a0.I3(a0Var, state);
            }
        }
        ft4.d dVar3 = state.f233567d;
        if (dVar3 != null && (dVar3 instanceof x25.v0)) {
            a0.J3(a0Var, state);
            if (z16) {
                a0.I3(a0Var, state);
            }
        }
        return oh5.f0.f319900a;
    }
}
