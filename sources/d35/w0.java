package d35;

/* loaded from: classes.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d1 f207994d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(d1 d1Var) {
        super(1);
        this.f207994d = d1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ft4.e eVar;
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        d1 d1Var = this.f207994d;
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof x25.f0)) {
            if (state.e()) {
                d1Var.J3(true);
                d1Var.I3().f().setOnClickListener(new v0(d1Var));
                com.tencent.mm.ui.tools.z3 z3Var = new com.tencent.mm.ui.tools.z3(d1Var.getActivity());
                z3Var.f197543b = (com.tencent.mm.ui.tools.w3) ((oh5.n) d1Var.f207844o).getValue();
                z3Var.e();
                d1Var.f207842m = z3Var;
                d1Var.K3(state);
            }
        }
        d1 d1Var2 = this.f207994d;
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof x25.b)) {
            d1Var2.K3(state);
            d1Var2.J3(state.e());
        }
        d1 d1Var3 = this.f207994d;
        ft4.d dVar3 = state.f233567d;
        if (dVar3 != null && (dVar3 instanceof x25.e)) {
            d1Var3.K3(state);
            d1Var3.J3(state.e());
        }
        if (state.e()) {
            d1 d1Var4 = this.f207994d;
            ft4.d dVar4 = state.f233567d;
            if (dVar4 != null && (dVar4 instanceof x25.r0) && (eVar = ((x25.r0) dVar4).f233568a) != null && (eVar instanceof x25.u0) && ((x25.u0) eVar).f419649b == x25.s0.f419636d) {
                d1Var4.K3(state);
            }
            d1 d1Var5 = this.f207994d;
            ft4.d dVar5 = state.f233567d;
            if (dVar5 != null && (dVar5 instanceof x25.v0)) {
                d1Var5.K3(state);
            }
            d1 d1Var6 = this.f207994d;
            ft4.d dVar6 = state.f233567d;
            if (dVar6 != null && (dVar6 instanceof x25.i0)) {
                d1Var6.K3(state);
            }
            d1 d1Var7 = this.f207994d;
            ft4.d dVar7 = state.f233567d;
            if (dVar7 != null && (dVar7 instanceof x25.h0)) {
                d1Var7.K3(state);
            }
            d1 d1Var8 = this.f207994d;
            ft4.d dVar8 = state.f233567d;
            if (dVar8 != null && (dVar8 instanceof x25.p)) {
                d1Var8.K3(state);
            }
            d1 d1Var9 = this.f207994d;
            ft4.d dVar9 = state.f233567d;
            if (dVar9 != null && (dVar9 instanceof x25.k0)) {
                d1Var9.K3(state);
            }
        }
        return oh5.f0.f319900a;
    }
}
