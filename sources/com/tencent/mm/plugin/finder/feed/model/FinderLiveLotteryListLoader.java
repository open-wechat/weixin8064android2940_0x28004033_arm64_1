package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import kotlin.Metadata;
import wq4.tr1;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0003\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderLiveLotteryListLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader;", "Lsf2/j5;", "com/tencent/mm/plugin/finder/feed/model/w3", "com/tencent/mm/plugin/finder/feed/model/x3", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderLiveLotteryListLoader extends BaseFeedLoader<sf2.j5> {

    /* renamed from: d, reason: collision with root package name */
    public final String f101625d;

    /* renamed from: e, reason: collision with root package name */
    public final long f101626e;

    /* renamed from: f, reason: collision with root package name */
    public final long f101627f;

    /* renamed from: g, reason: collision with root package name */
    public final String f101628g;

    /* renamed from: h, reason: collision with root package name */
    public final int f101629h;

    /* renamed from: i, reason: collision with root package name */
    public di5.l f101630i;

    /* renamed from: m, reason: collision with root package name */
    public tr1 f101631m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveLotteryListLoader(String lotteryId, long j16, long j17, String objectNonceId, int i16) {
        super(null);
        kotlin.jvm.internal.o.g(lotteryId, "lotteryId");
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        this.f101625d = lotteryId;
        this.f101626e = j16;
        this.f101627f = j17;
        this.f101628g = objectNonceId;
        this.f101629h = i16;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return new w3(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(response);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/model/FinderLiveLotteryListLoader", "com/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader", "onFetchDone", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", this, array);
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchDone(response);
        if (isInitOperation(response)) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/model/FinderLiveLotteryListLoader", "com/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader", "onFetchDone", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V");
            return;
        }
        response.getHasMore();
        x3 x3Var = response instanceof x3 ? (x3) response : null;
        this.f101631m = x3Var != null ? x3Var.f102581a : null;
        ah0.v.V(new y3(this, response));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/model/FinderLiveLotteryListLoader", "com/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader", "onFetchDone", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V");
    }
}
