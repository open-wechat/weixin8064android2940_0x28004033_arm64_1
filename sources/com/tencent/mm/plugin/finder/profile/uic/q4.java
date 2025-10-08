package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader;

/* loaded from: classes2.dex */
public final class q4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedUIC f117248d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4(FinderProfileFeedUIC finderProfileFeedUIC) {
        super(0);
        this.f117248d = finderProfileFeedUIC;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.finder.feed.model.internal.m0 m0Var = com.tencent.mm.plugin.finder.feed.model.internal.m0.f102163q;
        FinderProfileFeedUIC finderProfileFeedUIC = this.f117248d;
        String username = finderProfileFeedUIC.getUsername();
        kotlin.jvm.internal.o.d(username);
        return new FinderProfileFeedLoader(m0Var, username, finderProfileFeedUIC.getContextObj(), false, false, 0, new p4(finderProfileFeedUIC), false, 0L, null, 0, null, null, 8088, null);
    }
}
