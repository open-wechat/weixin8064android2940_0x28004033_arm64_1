package wk2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class d5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.v1 f392858d;

    /* renamed from: e */
    public final /* synthetic */ u5 f392859e;

    public d5(com.tencent.mm.ui.widget.dialog.v1 v1Var, u5 u5Var) {
        this.f392858d = v1Var;
        this.f392859e = u5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder$onClickShoppingService$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f392858d.o();
        u5 u5Var = this.f392859e;
        uk2.h1.O(u5Var.f393095d, null, u5Var.f393095d.v() ? 0 : 3, false, false, 12, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder$onClickShoppingService$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
