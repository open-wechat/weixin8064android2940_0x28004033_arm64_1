package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.autogen.events.ActivityFeedRemoveEvent;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;

/* loaded from: classes2.dex */
public final class r00 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ActivityFeedRemoveEvent f103040d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u00 f103041e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r00(ActivityFeedRemoveEvent activityFeedRemoveEvent, u00 u00Var) {
        super(0);
        this.f103040d = activityFeedRemoveEvent;
        this.f103041e = u00Var;
    }

    @Override // di5.a
    public Object invoke() {
        BaseFinderFeedLoader baseFinderFeedLoader;
        dl.f fVar = this.f103040d.f51312g;
        long j16 = fVar.f212761a;
        u00 u00Var = this.f103041e;
        if (j16 != 0) {
            BaseFeedLoader baseFeedLoader = u00Var.f101244s;
            baseFinderFeedLoader = baseFeedLoader instanceof BaseFinderFeedLoader ? (BaseFinderFeedLoader) baseFeedLoader : null;
            if (baseFinderFeedLoader != null) {
                baseFinderFeedLoader.remove(j16, true);
            }
        } else {
            BaseFeedLoader baseFeedLoader2 = u00Var.f101244s;
            baseFinderFeedLoader = baseFeedLoader2 instanceof BaseFinderFeedLoader ? (BaseFinderFeedLoader) baseFeedLoader2 : null;
            if (baseFinderFeedLoader != null) {
                baseFinderFeedLoader.removeByLocalId(fVar.f212762b, true);
            }
        }
        return oh5.f0.f319900a;
    }
}
