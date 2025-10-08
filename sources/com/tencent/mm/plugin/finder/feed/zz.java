package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.autogen.events.ActivityFeedRemoveEvent;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;

/* loaded from: classes2.dex */
public final class zz extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ActivityFeedRemoveEvent f105476d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c00 f105477e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz(ActivityFeedRemoveEvent activityFeedRemoveEvent, c00 c00Var) {
        super(0);
        this.f105476d = activityFeedRemoveEvent;
        this.f105477e = c00Var;
    }

    @Override // di5.a
    public Object invoke() {
        BaseFinderFeedLoader baseFinderFeedLoader;
        dl.f fVar = this.f105476d.f51312g;
        long j16 = fVar.f212761a;
        c00 c00Var = this.f105477e;
        if (j16 != 0) {
            BaseFeedLoader baseFeedLoader = c00Var.f103191e;
            baseFinderFeedLoader = baseFeedLoader instanceof BaseFinderFeedLoader ? (BaseFinderFeedLoader) baseFeedLoader : null;
            if (baseFinderFeedLoader != null) {
                baseFinderFeedLoader.remove(j16, true);
            }
        } else {
            BaseFeedLoader baseFeedLoader2 = c00Var.f103191e;
            baseFinderFeedLoader = baseFeedLoader2 instanceof BaseFinderFeedLoader ? (BaseFinderFeedLoader) baseFeedLoader2 : null;
            if (baseFinderFeedLoader != null) {
                baseFinderFeedLoader.removeByLocalId(fVar.f212762b, true);
            }
        }
        return oh5.f0.f319900a;
    }
}
