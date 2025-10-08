package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.FinderFeedShareRelativeListLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;

/* loaded from: classes2.dex */
public final class wb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ xb f105106d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb(xb xbVar) {
        super(0);
        this.f105106d = xbVar;
    }

    @Override // di5.a
    public Object invoke() {
        xb xbVar = this.f105106d;
        BaseFeedLoader baseFeedLoader = xbVar.f101244s;
        kotlin.jvm.internal.o.e(baseFeedLoader, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.FinderFeedShareRelativeListLoader");
        ((FinderFeedShareRelativeListLoader) baseFeedLoader).f101566d = xbVar.f105202u;
        BaseFeedLoader baseFeedLoader2 = xbVar.f101244s;
        if (baseFeedLoader2 != null) {
            baseFeedLoader2.requestRefresh();
        }
        return oh5.f0.f319900a;
    }
}
