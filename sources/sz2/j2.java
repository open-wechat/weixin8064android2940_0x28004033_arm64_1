package sz2;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.lk;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class j2 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n2 f359892d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x25.l0 f359893e;

    public j2(n2 n2Var, x25.l0 l0Var) {
        this.f359892d = n2Var;
        this.f359893e = l0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        ArrayList arrayList;
        qb3.o oVar = (qb3.o) obj;
        if ((oVar != null ? oVar.f335231a : null) == qb3.p.f335235f) {
            n2 n2Var = this.f359892d;
            WxRecyclerView wxRecyclerViewK = n2Var.L3().k();
            kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
            MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
            if (((mvvmListA == null || (arrayList = mvvmListA.f143239o) == null) ? 0 : arrayList.size()) > 0) {
                if (!n2Var.f359940h) {
                    n2Var.f359940h = true;
                    WxRecyclerView wxRecyclerViewK2 = n2Var.L3().k();
                    ViewGroup.LayoutParams layoutParams = wxRecyclerViewK2.getLayoutParams();
                    kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, lk.e(a3.f181960a, R.dimen.f36539dj));
                    wxRecyclerViewK2.setLayoutParams(marginLayoutParams);
                    hl.i1 i1VarL3 = n2Var.L3();
                    if (i1VarL3.f262694y == null) {
                        i1VarL3.f262694y = (FrameLayout) i1VarL3.f262670a.findViewById(R.id.gbu);
                    }
                    FrameLayout frameLayout = i1VarL3.f262694y;
                    if (frameLayout != null) {
                        l35.c cVar = new l35.c();
                        cVar.a(n2Var.getActivity());
                        m35.a aVar = new m35.a();
                        aVar.f302198d = n2Var.getActivity().getString(R.string.f48201mb4);
                        aVar.f302200f = n2Var.getActivity().getString(R.string.mbe);
                        aVar.f302199e = new g2(n2Var);
                        aVar.f302201g = new h2(n2Var);
                        m35.a aVar2 = cVar.f295632b;
                        cVar.f295632b = aVar;
                        cVar.c(aVar2, aVar);
                        frameLayout.addView(cVar.f295631a, new FrameLayout.LayoutParams(-1, -2));
                    }
                }
                n2.K3(n2Var, true);
            } else {
                n2.K3(n2Var, false);
            }
            if (this.f359893e.e()) {
                n2.K3(n2Var, false);
            }
        }
    }
}
