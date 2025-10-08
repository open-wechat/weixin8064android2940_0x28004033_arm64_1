package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;

/* loaded from: classes2.dex */
public final class le implements k75.c {

    /* renamed from: a */
    public final /* synthetic */ FinderProfileReplayLiveUIC f117096a;

    public le(FinderProfileReplayLiveUIC finderProfileReplayLiveUIC) {
        this.f117096a = finderProfileReplayLiveUIC;
    }

    @Override // k75.c
    public void a(boolean z16) {
        this.f117096a.B3().requestRefresh();
    }

    @Override // k75.c
    public boolean onLoadMore() {
        return BaseFeedLoader.requestLoadMore$default(this.f117096a.B3(), false, 1, null);
    }
}
