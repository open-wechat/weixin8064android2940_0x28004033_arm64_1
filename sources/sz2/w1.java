package sz2;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.ui.mvvm.list.SelectContactMvvmList;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ y1 f360002d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(y1 y1Var) {
        super(1);
        this.f360002d = y1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        if (((x25.n) state.a(x25.n.class)) != null) {
            y1 y1Var = this.f360002d;
            WxRecyclerView wxRecyclerViewK = ((hl.i1) ((oh5.n) y1Var.f360009d).getValue()).k();
            kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
            MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
            if (mvvmListA instanceof SelectContactMvvmList) {
                ((hl.i1) ((oh5.n) y1Var.f360009d).getValue()).l().setAlphabet(new String[]{"\u1f50d", "#"});
                ((SelectContactMvvmList) mvvmListA).f143245u.observe(y1Var.getActivity(), new v1(y1Var, mvvmListA));
            }
        }
        return oh5.f0.f319900a;
    }
}
