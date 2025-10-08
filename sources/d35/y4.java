package d35;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes.dex */
public final class y4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ a5 f208013d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y4(a5 a5Var) {
        super(1);
        this.f208013d = a5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        androidx.lifecycle.g0 g0Var;
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        a5 a5Var = this.f208013d;
        WxRecyclerView wxRecyclerViewK = a5Var.I3().k();
        kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
        MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
        if (mvvmListA != null && (g0Var = mvvmListA.f143245u) != null) {
            g0Var.observe(a5Var.getActivity(), new x4(a5Var));
        }
        return oh5.f0.f319900a;
    }
}
