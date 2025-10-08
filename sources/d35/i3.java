package d35;

import android.content.res.Resources;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.lk;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes.dex */
public final class i3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l3 f207882d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(l3 l3Var) {
        super(1);
        this.f207882d = l3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        View view;
        LinearLayout linearLayout;
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        l3 l3Var = this.f207882d;
        if (dVar != null && (dVar instanceof x25.o)) {
            x25.o oVar = (x25.o) dVar;
            View view2 = l3Var.f207921d;
            if (view2 != null && state.f419610o.size() > 0) {
                int iE = lk.e(l3Var.getActivity(), R.dimen.f36546dr);
                LinearLayout linearLayout2 = (LinearLayout) view2.findViewById(R.id.gxy);
                if (linearLayout2 != null) {
                    linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(linearLayout2.getWidth(), iE));
                }
            }
            ft4.f fVarD3 = l3Var.D3();
            if (fVarD3 != null) {
                WxRecyclerView wxRecyclerViewK = ((hl.i1) ((oh5.n) l3Var.f207922e).getValue()).k();
                kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
                fVarD3.v(new x25.m(oVar.f419625b, oVar.f419626c, wxRecyclerViewK));
            }
        }
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof x25.r)) {
            x25.r rVar = (x25.r) dVar2;
            if (!((Boolean) ((oh5.n) l3Var.f207923f).getValue()).booleanValue() && (view = l3Var.f207921d) != null && (linearLayout = (LinearLayout) view.findViewById(R.id.gxy)) != null) {
                linearLayout.setLayoutParams(new LinearLayout.LayoutParams(linearLayout.getWidth(), rVar.f419631b));
            }
        }
        return oh5.f0.f319900a;
    }
}
