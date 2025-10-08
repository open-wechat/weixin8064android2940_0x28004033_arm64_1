package wk2;

import android.view.View;
import java.util.ArrayList;
import wq4.os5;

/* loaded from: classes3.dex */
public final class z4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u5 f393162d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ os5 f393163e;

    public z4(u5 u5Var, os5 os5Var) {
        this.f393162d = u5Var;
        this.f393163e = os5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder$checkTitleGroup$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u5 u5Var = this.f393162d;
        kotlinx.coroutines.x0 x0Var = u5Var.f393098g;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, null, null, new y4(u5Var, this.f393163e, null), 3, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder$checkTitleGroup$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
