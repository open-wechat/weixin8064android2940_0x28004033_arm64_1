package com.tencent.mm.plugin.profile.ui.tab;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class c2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v2 f145181d;

    public c2(v2 v2Var) {
        this.f145181d = v2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView$updateDesc$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((rd5.t0) rd5.t0.f344539d).j(new xf3.a(0L, "", 0L, 0L, 0L, 403L), 100L);
        d0 d0Var = (d0) this.f145181d.f145395c;
        d0Var.getClass();
        m mVar = m.f145284a;
        bu0.v0.f17957a.a(new b0(d0Var));
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView$updateDesc$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
