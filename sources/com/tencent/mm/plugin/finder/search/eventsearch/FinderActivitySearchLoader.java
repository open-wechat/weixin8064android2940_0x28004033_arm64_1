package com.tencent.mm.plugin.finder.search.eventsearch;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.internal.a0;
import com.tencent.mm.plugin.finder.feed.model.internal.p0;
import di5.l;
import ie0.a;
import java.util.ArrayList;
import kotlin.Metadata;
import nt0.kc;
import qk2.b;
import qk2.e;
import rk2.o;
import sf2.j5;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u0006B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/search/eventsearch/FinderActivitySearchLoader;", "Lrk2/o;", "Lcom/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader;", "Lsf2/j5;", "<init>", "()V", "qk2/a", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderActivitySearchLoader extends BaseFeedLoader<j5> implements o {

    /* renamed from: d, reason: collision with root package name */
    public String f118238d;

    /* renamed from: e, reason: collision with root package name */
    public int f118239e;

    /* renamed from: f, reason: collision with root package name */
    public l f118240f;

    /* renamed from: g, reason: collision with root package name */
    public final String f118241g;

    public FinderActivitySearchLoader() {
        super(null, 1, 0 == true ? 1 : 0);
        this.f118238d = "";
        this.f118241g = String.valueOf(kc.c());
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public p0 createDataFetch() {
        return new b(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public a0 createDataMerger() {
        return new e(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse iResponse) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(iResponse);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/finder/search/eventsearch/FinderActivitySearchLoader", "com/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader", "onFetchDone", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", this, array);
        super.onFetchDone(iResponse);
        a.h(this, "com/tencent/mm/plugin/finder/search/eventsearch/FinderActivitySearchLoader", "com/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader", "onFetchDone", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V");
    }
}
