package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.autogen.events.FeedStickyEvent;

/* loaded from: classes2.dex */
public final class g5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedUIC f116809d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g5(FinderProfileFeedUIC finderProfileFeedUIC) {
        super(1);
        this.f116809d = finderProfileFeedUIC;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FeedStickyEvent it = (FeedStickyEvent) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FinderProfileFeedUIC finderProfileFeedUIC = this.f116809d;
        finderProfileFeedUIC.getRlLayout().E(false);
        finderProfileFeedUIC.getFeedLoader().clearStoreCache();
        finderProfileFeedUIC.getFeedLoader().requestRefresh();
        return oh5.f0.f319900a;
    }
}
