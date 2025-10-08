package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class rk implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ vk f113062d;

    public rk(vk vkVar) {
        this.f113062d = vkVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveLicensePanelWidget$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f113062d.a();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveLicensePanelWidget$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
