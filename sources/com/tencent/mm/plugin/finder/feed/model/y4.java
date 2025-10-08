package com.tencent.mm.plugin.finder.feed.model;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class y4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderMemberFeedLoader f102614d;

    public y4(FinderMemberFeedLoader finderMemberFeedLoader) {
        this.f102614d = finderMemberFeedLoader;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView = this.f102614d.f101646d;
        if (recyclerView != null) {
            recyclerView.C0();
        }
    }
}
