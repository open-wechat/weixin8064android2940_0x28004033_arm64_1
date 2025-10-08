package com.tencent.mm.plugin.finder.drama.promotion;

import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.internal.p0;
import d42.m;
import di5.l;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/drama/promotion/FinderNativeDramaPromotionFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "d42/m", "d42/n", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderNativeDramaPromotionFeedLoader extends BaseFinderFeedLoader {

    /* renamed from: d */
    public l f99510d;

    /* renamed from: e */
    public long f99511e;

    /* renamed from: f */
    public boolean f99512f;

    /* renamed from: g */
    public int f99513g;

    public FinderNativeDramaPromotionFeedLoader() {
        super(null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public p0 createDataFetch() {
        return new m(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        l lVar;
        o.g(response, "response");
        super.onFetchDone(response);
        if (isInitOperation(response) || (lVar = this.f99510d) == null) {
            return;
        }
        lVar.invoke(response);
    }
}
