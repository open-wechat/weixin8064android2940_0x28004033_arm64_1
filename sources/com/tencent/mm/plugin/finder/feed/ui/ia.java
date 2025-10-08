package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;

/* loaded from: classes9.dex */
public final class ia implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveHistoryUI f104396d;

    public ia(FinderLiveHistoryUI finderLiveHistoryUI) {
        this.f104396d = finderLiveHistoryUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderRefreshLayout finderRefreshLayout = this.f104396d.f103586w;
        if (finderRefreshLayout != null) {
            finderRefreshLayout.c();
        }
    }
}
