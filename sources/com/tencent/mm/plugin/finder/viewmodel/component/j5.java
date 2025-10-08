package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class j5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ s5 f126733d;

    public j5(s5 s5Var) {
        this.f126733d = s5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderBaseCreateAccountHalfScreenUIC$initView$2$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s5 s5Var = this.f126733d;
        com.tencent.mm.ui.widget.dialog.v1 v1Var = s5Var.f127729d;
        if (v1Var != null) {
            v1Var.p(true);
        }
        s5Var.E3();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderBaseCreateAccountHalfScreenUIC$initView$2$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
