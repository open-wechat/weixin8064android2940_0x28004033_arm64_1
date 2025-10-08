package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class xt implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ku f113652d;

    public xt(ku kuVar) {
        this.f113652d = kuVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveReplayGenWidget$initContentView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f113652d.a();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveReplayGenWidget$initContentView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
