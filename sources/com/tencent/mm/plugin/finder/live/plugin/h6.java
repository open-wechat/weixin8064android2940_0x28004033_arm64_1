package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class h6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n6 f106817d;

    public h6(n6 n6Var) {
        this.f106817d = n6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLikePlugin$showApplaudTip$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f106817d.f107523u.performClick();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLikePlugin$showApplaudTip$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
