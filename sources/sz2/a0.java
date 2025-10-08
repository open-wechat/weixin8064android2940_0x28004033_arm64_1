package sz2;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ d0 f359829d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(d0 d0Var) {
        super(1);
        this.f359829d = d0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        androidx.lifecycle.g0 g0Var;
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        d0 d0Var = this.f359829d;
        WxRecyclerView wxRecyclerViewK = ((hl.i1) ((oh5.n) d0Var.f359843d).getValue()).k();
        kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
        MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
        if (mvvmListA != null && (g0Var = mvvmListA.f143245u) != null) {
            g0Var.observe(d0Var.getActivity(), new z(d0Var));
        }
        return oh5.f0.f319900a;
    }
}
