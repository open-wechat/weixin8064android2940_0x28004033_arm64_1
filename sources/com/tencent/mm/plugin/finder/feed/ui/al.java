package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class al implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderTopicFeedUI f103946d;

    public al(FinderTopicFeedUI finderTopicFeedUI) {
        this.f103946d = finderTopicFeedUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderTopicFeedUI$initCustomActionBar$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ConcurrentHashMap concurrentHashMap = FinderTopicFeedUI.F;
        this.f103946d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderTopicFeedUI$initCustomActionBar$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
