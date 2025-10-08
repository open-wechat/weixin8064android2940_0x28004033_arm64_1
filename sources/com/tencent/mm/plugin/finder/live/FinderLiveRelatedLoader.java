package com.tencent.mm.plugin.finder.live;

import android.content.Context;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.internal.p0;
import com.tencent.mm.plugin.finder.live.model.FinderLiveRelatedBaseLoader;
import di5.l;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import v52.w2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/FinderLiveRelatedLoader;", "Lcom/tencent/mm/plugin/finder/live/model/FinderLiveRelatedBaseLoader;", "<init>", "()V", "v52/u2", "v52/v2", "v52/w2", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderLiveRelatedLoader extends FinderLiveRelatedBaseLoader {

    /* renamed from: n */
    public final w2 f105639n;

    /* renamed from: o */
    public Context f105640o;

    public FinderLiveRelatedLoader() {
        super(null);
        this.f105639n = new w2(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public p0 createDataFetch() {
        return this.f105639n;
    }

    @Override // com.tencent.mm.plugin.finder.live.model.FinderLiveRelatedBaseLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        o.g(response, "response");
        l lVar = this.f105845d;
        if (lVar != null) {
            lVar.invoke(response);
        }
        if (4 != response.getPullType()) {
            setInnerLoadingMore(false);
        }
    }
}
