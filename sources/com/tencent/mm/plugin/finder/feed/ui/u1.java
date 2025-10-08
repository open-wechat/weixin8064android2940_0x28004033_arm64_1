package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class u1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderBaseFeedUI f104770d;

    public u1(FinderBaseFeedUI finderBaseFeedUI) {
        this.f104770d = finderBaseFeedUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderBaseFeedUI$fixActionBarStatus$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderBaseFeedUI finderBaseFeedUI = this.f104770d;
        com.tencent.mm.ui.vd.f(finderBaseFeedUI.getTaskId(), new s1(finderBaseFeedUI));
        com.tencent.mm.ui.ui.g(finderBaseFeedUI, true, true, new t1(finderBaseFeedUI));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderBaseFeedUI$fixActionBarStatus$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
