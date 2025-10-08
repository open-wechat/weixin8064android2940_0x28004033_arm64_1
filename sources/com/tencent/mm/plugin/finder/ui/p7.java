package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.presenter.contract.FinderLikedFeedContract;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class p7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLikedFeedUI f121913d;

    public p7(FinderLikedFeedUI finderLikedFeedUI) {
        this.f121913d = finderLikedFeedUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderLikedFeedUI$fixActionBarStatus$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean zT0 = com.tencent.mm.ui.oj.t0();
        FinderLikedFeedUI finderLikedFeedUI = this.f121913d;
        if (zT0) {
            FinderLikedFeedContract.LikedTimelinePresenter likedTimelinePresenter = finderLikedFeedUI.f120923v;
            if (likedTimelinePresenter == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            BaseFinderFeedLoader baseFinderFeedLoader = likedTimelinePresenter.f115729g;
            Intent intent = finderLikedFeedUI.getIntent();
            FinderLikedFeedContract.LikedTimelinePresenter likedTimelinePresenter2 = finderLikedFeedUI.f120923v;
            if (likedTimelinePresenter2 == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            BaseFeedLoader.saveCache$default(baseFinderFeedLoader, intent, likedTimelinePresenter2.f115729g.getInitPos(), null, 4, null);
            com.tencent.mm.ui.ui.g(finderLikedFeedUI, true, true, new n7(finderLikedFeedUI));
        } else {
            com.tencent.mm.ui.vd.f(finderLikedFeedUI.getTaskId(), new o7(finderLikedFeedUI));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderLikedFeedUI$fixActionBarStatus$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
