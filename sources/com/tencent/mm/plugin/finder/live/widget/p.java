package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f112771d;

    public p(d0 d0Var) {
        this.f112771d = d0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/BaseBottomPanelSheetPage$initRootView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f112771d.H();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/BaseBottomPanelSheetPage$initRootView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
