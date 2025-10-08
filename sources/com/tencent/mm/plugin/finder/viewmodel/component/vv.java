package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class vv implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.view.w2 f128135d;

    public vv(com.tencent.mm.plugin.finder.view.w2 w2Var) {
        this.f128135d = w2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderPrivateMsgSecurityRemindApi$showSecurityRemindHalfIfNeeded$bm$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.finder.view.w2 w2Var = this.f128135d;
        w2Var.f125222o = false;
        w2Var.h();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderPrivateMsgSecurityRemindApi$showSecurityRemindHalfIfNeeded$bm$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
