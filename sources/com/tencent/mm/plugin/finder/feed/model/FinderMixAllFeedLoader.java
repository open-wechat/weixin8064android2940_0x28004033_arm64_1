package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderMixAllFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "com/tencent/mm/plugin/finder/feed/model/i5", "com/tencent/mm/plugin/finder/feed/model/j5", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderMixAllFeedLoader extends BaseFinderFeedLoader {

    /* renamed from: m */
    public static final /* synthetic */ int f101664m = 0;

    /* renamed from: d */
    public final boolean f101665d;

    /* renamed from: e */
    public final int f101666e;

    /* renamed from: f */
    public final int f101667f;

    /* renamed from: g */
    public boolean f101668g;

    /* renamed from: h */
    public di5.l f101669h;

    /* renamed from: i */
    public di5.a f101670i;

    public FinderMixAllFeedLoader(boolean z16, al2 al2Var, int i16, int i17) {
        super(al2Var);
        this.f101665d = z16;
        this.f101666e = i16;
        this.f101667f = i17;
        this.f101668g = true;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return new i5(this, this.f101666e, this.f101667f);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public com.tencent.mm.plugin.finder.feed.model.internal.a0 createDataMerger() {
        return new l5(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public int getPageName() {
        int i16 = this.f101666e;
        if (i16 == 1) {
            return 2;
        }
        if (i16 == 2) {
            return 10;
        }
        if (i16 != 4) {
            return 31;
        }
        return this.f101667f == 2 ? 35 : 34;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public boolean ifDelLiveFeed() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public void onDead() {
        super.onDead();
        this.f101669h = null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        di5.a aVar;
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchDone(response);
        if (isInitOperation(response)) {
            di5.l lVar = this.f101669h;
            if (lVar != null) {
                this.f101668g = response.getHasMore();
                lVar.invoke(response);
                return;
            }
            return;
        }
        this.f101668g = response.getHasMore();
        di5.l lVar2 = this.f101669h;
        if (lVar2 != null) {
            lVar2.invoke(response);
        }
        if (!(2 == response.getPullType()) || response.getHasMore() || (aVar = this.f101670i) == null) {
            return;
        }
        aVar.invoke();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public void onFetchRefreshDone(IResponse response) {
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchRefreshDone(response);
        boolean z16 = response instanceof j5;
    }
}
