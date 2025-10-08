package com.tencent.mm.plugin.finder.live.loader;

import ah0.v;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.internal.p0;
import di5.l;
import ie0.a;
import java.util.ArrayList;
import k92.m;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import sf2.j5;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0003\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/loader/FinderLivePurchaseContentListLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader;", "Lsf2/j5;", "k92/m", "k92/n", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderLivePurchaseContentListLoader extends BaseFeedLoader<j5> {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f105811d;

    /* renamed from: e, reason: collision with root package name */
    public l f105812e;

    public FinderLivePurchaseContentListLoader(boolean z16) {
        super(null, 1, 0 == true ? 1 : 0);
        this.f105811d = z16;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public p0 createDataFetch() {
        return new m(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(response);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/finder/live/loader/FinderLivePurchaseContentListLoader", "com/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader", "onFetchDone", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", this, array);
        o.g(response, "response");
        if (this.f105811d) {
            super.onFetchDone(response);
        }
        if (2 == response.getPullType()) {
            setInnerLoadingMore(false);
        }
        v.V(new k92.o(this, response));
        a.h(this, "com/tencent/mm/plugin/finder/live/loader/FinderLivePurchaseContentListLoader", "com/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader", "onFetchDone", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V");
    }
}
