package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class pd implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLoaderFeedSupportSlideUI f104628d;

    public pd(FinderLoaderFeedSupportSlideUI finderLoaderFeedSupportSlideUI) {
        this.f104628d = finderLoaderFeedSupportSlideUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedSupportSlideUI$fixActionBarStatus$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderLoaderFeedSupportSlideUI finderLoaderFeedSupportSlideUI = this.f104628d;
        com.tencent.mm.ui.vd.f(finderLoaderFeedSupportSlideUI.getTaskId(), new od(finderLoaderFeedSupportSlideUI));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedSupportSlideUI$fixActionBarStatus$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
