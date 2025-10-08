package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class dy implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ qy f111630d;

    public dy(qy qyVar) {
        this.f111630d = qyVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveTaskPanel$initContentView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d0.h(this.f111630d, false, 1, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveTaskPanel$initContentView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
