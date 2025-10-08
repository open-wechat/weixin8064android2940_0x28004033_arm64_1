package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class sk implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vk f113140d;

    public sk(vk vkVar) {
        this.f113140d = vkVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveLicensePanelWidget$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f113140d.a();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveLicensePanelWidget$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
