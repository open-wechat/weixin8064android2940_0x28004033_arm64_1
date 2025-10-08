package com.tencent.mm.plugin.finder.live.loader;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.internal.a0;
import com.tencent.mm.plugin.finder.feed.model.internal.p0;
import di5.l;
import ie0.a;
import java.util.ArrayList;
import k92.v;
import k92.x;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import sf2.j5;
import wq4.al2;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0003\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/loader/FinderProfileLiveUserPageLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader;", "Lsf2/j5;", "k92/v", "k92/w", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileLiveUserPageLoader extends BaseFeedLoader<j5> {

    /* renamed from: d */
    public final String f105813d;

    /* renamed from: e */
    public final String f105814e;

    /* renamed from: f */
    public final boolean f105815f;

    /* renamed from: g */
    public l f105816g;

    /* renamed from: h */
    public l f105817h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderProfileLiveUserPageLoader(String targetUsername, String myUsername, boolean z16, al2 al2Var) {
        super(al2Var);
        o.g(targetUsername, "targetUsername");
        o.g(myUsername, "myUsername");
        this.f105813d = targetUsername;
        this.f105814e = myUsername;
        this.f105815f = z16;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public p0 createDataFetch() {
        return new v(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public a0 createDataMerger() {
        return new x(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public void onDead() {
        super.onDead();
        this.f105816g = null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(response);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/finder/live/loader/FinderProfileLiveUserPageLoader", "com/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader", "onFetchDone", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", this, array);
        o.g(response, "response");
        if (this.f105815f) {
            super.onFetchDone(response);
            if (isInitOperation(response)) {
                a.h(this, "com/tencent/mm/plugin/finder/live/loader/FinderProfileLiveUserPageLoader", "com/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader", "onFetchDone", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V");
                return;
            }
        }
        if (2 == response.getPullType()) {
            setInnerLoadingMore(false);
        }
        l lVar = this.f105816g;
        if (lVar != null) {
            lVar.invoke(response);
        }
        a.h(this, "com/tencent/mm/plugin/finder/live/loader/FinderProfileLiveUserPageLoader", "com/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader", "onFetchDone", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V");
    }
}
