package ei2;

import android.content.Context;
import android.view.View;
import bv4.n0;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;
import qo4.w1;

/* loaded from: classes6.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f221582d;

    public r(x xVar) {
        this.f221582d = xVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/ui/special/uic/FinderLiveThemeActionBarUIC$initView$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x xVar = this.f221582d;
        xVar.getClass();
        i1 i1Var = new i1((Context) xVar.getActivity(), 0, true);
        i1Var.f198461i = new t(xVar);
        i1Var.f198469q = new u(xVar);
        if (xVar.f221600n == null) {
            ((com.tencent.mm.pluginsdk.forward.m) ((w1) n0.c(w1.class))).getClass();
            xVar.f221600n = new com.tencent.mm.pluginsdk.forward.m();
        }
        w1 w1Var = xVar.f221600n;
        if (w1Var != null) {
            ((com.tencent.mm.pluginsdk.forward.m) w1Var).ga(xVar.getContext(), i1Var, 2, null, new w(i1Var, xVar));
        }
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/ui/special/uic/FinderLiveThemeActionBarUIC$initView$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
