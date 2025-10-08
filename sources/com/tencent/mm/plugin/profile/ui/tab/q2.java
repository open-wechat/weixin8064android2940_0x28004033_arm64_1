package com.tencent.mm.plugin.profile.ui.tab;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class q2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v2 f145316d;

    public q2(v2 v2Var) {
        this.f145316d = v2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView$updateIp$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((d0) this.f145316d.f145395c).a();
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView$updateIp$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
