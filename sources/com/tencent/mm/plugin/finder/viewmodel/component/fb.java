package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;

/* loaded from: classes9.dex */
public final class fb implements k75.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderEmojiListUIC f126344a;

    public fb(FinderEmojiListUIC finderEmojiListUIC) {
        this.f126344a = finderEmojiListUIC;
    }

    @Override // k75.c
    public void a(boolean z16) {
    }

    @Override // k75.c
    public boolean onLoadMore() {
        return BaseFeedLoader.requestLoadMore$default(this.f126344a.D3(), false, 1, null);
    }
}
