package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.view.refresh.FinderProfileLoaderMoreFooter;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class n5 implements k75.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedUIC f117161a;

    public n5(FinderProfileFeedUIC finderProfileFeedUIC) {
        this.f117161a = finderProfileFeedUIC;
    }

    @Override // k75.c
    public void a(boolean z16) {
        this.f117161a.getFeedLoader().tryPullTopLoadMore();
    }

    @Override // k75.c
    public boolean onLoadMore() {
        View viewFindViewById;
        FinderProfileFeedUIC finderProfileFeedUIC = this.f117161a;
        FinderProfileLoaderMoreFooter finderProfileLoaderMoreFooter = finderProfileFeedUIC.A;
        if (finderProfileLoaderMoreFooter != null && (viewFindViewById = finderProfileLoaderMoreFooter.findViewById(R.id.ilh)) != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/refresh/FinderProfileLoaderMoreFooter", "onLoadMoreStart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/view/refresh/FinderProfileLoaderMoreFooter", "onLoadMoreStart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return BaseFeedLoader.requestLoadMore$default(finderProfileFeedUIC.getFeedLoader(), false, 1, null);
    }
}
