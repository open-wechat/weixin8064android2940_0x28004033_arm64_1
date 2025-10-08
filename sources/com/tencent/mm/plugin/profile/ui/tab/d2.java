package com.tencent.mm.plugin.profile.ui.tab;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class d2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v2 f145186d;

    public d2(v2 v2Var) {
        this.f145186d = v2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView$updateDesc$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((rd5.t0) rd5.t0.f344539d).j(new xf3.a(0L, (48 & 32) != 0 ? "" : null, 0L, 0L, 0L, 401L), 100L);
        ((d0) this.f145186d.f145395c).a();
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView$updateDesc$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
