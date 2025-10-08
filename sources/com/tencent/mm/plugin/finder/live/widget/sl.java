package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class sl implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f113141d;

    public sl(di5.l lVar) {
        this.f113141d = lVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveLoadingTipWidget$showVerificationLayerInfo$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f113141d.invoke(Boolean.TRUE);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveLoadingTipWidget$showVerificationLayerInfo$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
