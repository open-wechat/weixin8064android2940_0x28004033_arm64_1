package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class r7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveLocationView f110259d;

    public r7(FinderLiveLocationView finderLiveLocationView) {
        this.f110259d = finderLiveLocationView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveLocationView$init$itemClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderLiveLocationView finderLiveLocationView = this.f110259d;
        FinderLiveLocationView.e(finderLiveLocationView, 2);
        finderLiveLocationView.g();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveLocationView$init$itemClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
