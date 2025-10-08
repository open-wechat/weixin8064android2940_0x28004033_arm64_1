package com.tencent.mm.plugin.profile.ui.tab;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class f2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v2 f145218d;

    public f2(v2 v2Var) {
        this.f145218d = v2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView$updateDialogMenu$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ContactWidgetTabBizInfo.d(((i3) ((d0) this.f145218d.f145395c).f145184a.f145373i).f145246a);
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView$updateDialogMenu$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
