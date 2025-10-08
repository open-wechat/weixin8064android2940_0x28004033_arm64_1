package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.autogen.events.FinderFavTopicUpdateEvent;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderFavFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "com/tencent/mm/plugin/finder/feed/model/b1", "com/tencent/mm/plugin/finder/feed/model/c1", "com/tencent/mm/plugin/finder/feed/model/d1", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFavFeedLoader extends BaseFinderFeedLoader {

    /* renamed from: d */
    public final String f101541d;

    /* renamed from: e */
    public final boolean f101542e;

    /* renamed from: f */
    public di5.l f101543f;

    /* renamed from: g */
    public int f101544g;

    /* renamed from: h */
    public boolean f101545h;

    /* renamed from: i */
    public d1 f101546i;

    /* renamed from: m */
    public long f101547m;

    /* renamed from: n */
    public final ArrayList f101548n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFavFeedLoader(String finderUserName, al2 al2Var, boolean z16) {
        super(al2Var);
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        this.f101541d = finderUserName;
        this.f101542e = z16;
        this.f101546i = d1.f101896d;
        this.f101548n = new ArrayList();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return new b1(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public com.tencent.mm.plugin.finder.feed.model.internal.a0 createDataMerger() {
        return new f1(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public int getPageName() {
        return 10;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchDone(response);
        if (isInitOperation(response)) {
            return;
        }
        if (response.getPullType() == 0 && (response instanceof c1)) {
            c1 c1Var = (c1) response;
            this.f101544g = c1Var.f101877a;
            if (this.f101547m == 0) {
                String tag = getF113903f();
                StringBuilder sb6 = new StringBuilder("initTopics size:");
                List list = c1Var.f101878b;
                int i16 = 0;
                sb6.append(list != null ? list.size() : 0);
                com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
                if (list != null) {
                    int size = list.size() <= Integer.MAX_VALUE ? list.size() : Integer.MAX_VALUE;
                    while (true) {
                        arrayList = this.f101548n;
                        if (i16 >= size) {
                            break;
                        }
                        arrayList.add(list.get(i16));
                        i16++;
                    }
                    FinderFavTopicUpdateEvent finderFavTopicUpdateEvent = new FinderFavTopicUpdateEvent();
                    finderFavTopicUpdateEvent.f51621g.f212791a = arrayList;
                    finderFavTopicUpdateEvent.e();
                }
            }
        }
        this.f101545h = response.getHasMore();
        di5.l lVar = this.f101543f;
        if (lVar != null) {
            lVar.invoke(response);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public int remove(long j16, boolean z16) {
        s9 s9VarA;
        if (this.f101547m != 0 && (s9VarA = getStore().a("0")) != null) {
            ArrayList arrayList = s9VarA.f102466a;
            Iterator it = arrayList.iterator();
            int i16 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i16 = -1;
                    break;
                }
                if (((sf2.j5) it.next()).getItemId() == j16) {
                    break;
                }
                i16++;
            }
            if (i16 != -1) {
                arrayList.remove(i16);
            }
            com.tencent.mm.sdk.platformtools.m2.j(getF113903f(), "remove from all index:" + i16, null);
        }
        return super.remove(j16, z16);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public boolean requestLoadMore(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j(getF113903f(), "requestLoadMore hasMore:" + this.f101545h, null);
        if (this.f101542e || this.f101545h) {
            return super.requestLoadMore(z16);
        }
        return false;
    }
}
