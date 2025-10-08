package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;

/* loaded from: classes2.dex */
public final class zk implements k75.c {

    /* renamed from: a */
    public final /* synthetic */ il f117573a;

    public zk(il ilVar) {
        this.f117573a = ilVar;
    }

    @Override // k75.c
    public void a(boolean z16) {
        this.f117573a.getFeedLoader().tryPullTopLoadMore();
    }

    @Override // k75.c
    public boolean onLoadMore() {
        return BaseFeedLoader.requestLoadMore$default(this.f117573a.getFeedLoader(), false, 1, null);
    }
}
