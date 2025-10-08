package sz2;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes.dex */
public final class k2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ n2 f359900d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(n2 n2Var) {
        super(1);
        this.f359900d = n2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        androidx.lifecycle.g0 g0Var;
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        n2 n2Var = this.f359900d;
        WxRecyclerView wxRecyclerViewK = n2Var.L3().k();
        kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
        MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
        if (mvvmListA != null && (g0Var = mvvmListA.f143245u) != null) {
            g0Var.observe(n2Var.getActivity(), new j2(n2Var, state));
        }
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof x25.b)) {
            n2.K3(n2Var, !state.e());
        }
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof x25.e)) {
            n2.K3(n2Var, !state.e());
        }
        ft4.d dVar3 = state.f233567d;
        if (dVar3 != null && (dVar3 instanceof x25.l)) {
            n2.J3(n2Var);
        }
        return oh5.f0.f319900a;
    }
}
