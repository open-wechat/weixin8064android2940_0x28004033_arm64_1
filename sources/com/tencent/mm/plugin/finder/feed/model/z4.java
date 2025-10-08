package com.tencent.mm.plugin.finder.feed.model;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class z4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderMemberFeedLoader f102631d;

    public z4(FinderMemberFeedLoader finderMemberFeedLoader) {
        this.f102631d = finderMemberFeedLoader;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView = this.f102631d.f101646d;
        if (recyclerView != null) {
            recyclerView.C0();
        }
    }
}
