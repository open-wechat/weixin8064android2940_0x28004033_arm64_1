package com.tencent.mm.plugin.finder.feed.model;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class x4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderMemberFeedLoader f102586d;

    public x4(FinderMemberFeedLoader finderMemberFeedLoader) {
        this.f102586d = finderMemberFeedLoader;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView = this.f102586d.f101646d;
        if (recyclerView != null) {
            recyclerView.C0();
        }
    }
}
