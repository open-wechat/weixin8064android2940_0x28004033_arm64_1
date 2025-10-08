package com.tencent.mm.plugin.finder.loader;

import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FinderAtFeedUpdateEvent;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.internal.a0;
import com.tencent.mm.plugin.finder.feed.model.internal.m0;
import com.tencent.mm.plugin.finder.feed.model.internal.p0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import di5.a;
import di5.l;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oe2.j;
import oe2.m;
import oe2.n;
import oe2.p;
import oe2.q;
import sf2.j5;
import wq4.al2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/loader/FinderAtFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "oe2/j", "oe2/m", "oe2/n", "oe2/o", "oe2/p", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderAtFeedLoader extends BaseFinderFeedLoader {

    /* renamed from: d */
    public final m0 f113901d;

    /* renamed from: e */
    public final String f113902e;

    /* renamed from: f */
    public String f113903f;

    /* renamed from: g */
    public a f113904g;

    /* renamed from: h */
    public l f113905h;

    /* renamed from: i */
    public p f113906i;

    /* renamed from: m */
    public n f113907m;

    /* renamed from: n */
    public int f113908n;

    /* renamed from: o */
    public List f113909o;

    /* renamed from: p */
    public final FinderAtFeedLoader$updateAtFeedListener$1 f113910p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.tencent.mm.plugin.finder.loader.FinderAtFeedLoader$updateAtFeedListener$1] */
    public FinderAtFeedLoader(m0 loaderScene, String finderUsername, al2 al2Var) {
        super(al2Var);
        o.g(loaderScene, "loaderScene");
        o.g(finderUsername, "finderUsername");
        this.f113901d = loaderScene;
        this.f113902e = finderUsername;
        this.f113903f = "Finder.AtTimelineLoader";
        this.f113906i = p.f319047d;
        this.f113907m = n.f319007d;
        final b0 b0Var = b0.f50648d;
        this.f113910p = new IListener<FinderAtFeedUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.loader.FinderAtFeedLoader$updateAtFeedListener$1
            {
                this.__eventId = 1648420458;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderAtFeedUpdateEvent event = (FinderAtFeedUpdateEvent) iEvent;
                o.g(event, "event");
                FinderAtFeedLoader finderAtFeedLoader = this.f113911d;
                m2.j(finderAtFeedLoader.f113903f, "hideAtFeedListener : null  feedid: null", null);
                Integer num = event.f51605g != null ? 0 : null;
                if (q.f319087a[finderAtFeedLoader.f113901d.ordinal()] == 1 && ((num != null && num.intValue() == 3) || (num != null && num.intValue() == 4))) {
                    m2.j(finderAtFeedLoader.f113903f, "notifyAtFeedChange feedId:null, type:" + num, null);
                    Iterator it = finderAtFeedLoader.getDataList().iterator();
                    while (it.hasNext()) {
                        j5 j5Var = (j5) it.next();
                        if (j5Var instanceof BaseFinderFeed) {
                            ((BaseFinderFeed) j5Var).getFeedObject().getId();
                        }
                    }
                    if ((num == null || num.intValue() != 3) && num != null) {
                        num.intValue();
                    }
                }
                return true;
            }
        };
    }

    public final void c(int i16, boolean z16) {
        if (i16 < 0 || i16 >= getDataList().size()) {
            return;
        }
        m2.j(this.f113903f, "notifyFeedTip position:" + i16 + " isShow:" + z16, null);
        getDispatcher().c(i16, 1, new oh5.l(23, Boolean.valueOf(z16)));
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public p0 createDataFetch() {
        return new j(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public a0 createDataMerger() {
        return new m(this);
    }

    public final void d(List changedVisibleList, int i16) {
        j5 j5Var;
        FinderItem feedObject;
        o.g(changedVisibleList, "changedVisibleList");
        Iterator it = changedVisibleList.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            Iterator it5 = getDataList().iterator();
            boolean z16 = false;
            int i17 = 0;
            while (true) {
                if (!it5.hasNext()) {
                    i17 = -1;
                    break;
                }
                j5 j5Var2 = (j5) it5.next();
                BaseFinderFeed baseFinderFeed = j5Var2 instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var2 : null;
                if ((baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || feedObject.getId() != jLongValue) ? false : true) {
                    break;
                } else {
                    i17++;
                }
            }
            DataBuffer dataList = getDataList();
            if (i17 >= 0 && i17 < dataList.size()) {
                z16 = true;
            }
            if (!z16) {
                dataList = null;
            }
            if (dataList != null && (j5Var = (j5) dataList.get(i17)) != null) {
                BaseFinderFeed baseFinderFeed2 = j5Var instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var : null;
                FinderItem feedObject2 = baseFinderFeed2 != null ? baseFinderFeed2.getFeedObject() : null;
                if (feedObject2 != null) {
                    feedObject2.setMentionListSelected(i16);
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.DataStore
    /* renamed from: getTAG, reason: from getter */
    public String getB() {
        return this.f113903f;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public boolean isObservePostEvent() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public void onAlive() {
        super.onAlive();
        alive();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public void onDead() {
        super.onDead();
        dead();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        a aVar;
        l lVar;
        o.g(response, "response");
        super.onFetchDone(response);
        this.f113907m = getDataListJustForAdapter().size() > 0 ? n.f319009f : (!(response instanceof oe2.o) || ((oe2.o) response).f319023a <= 0) ? n.f319008e : n.f319010g;
        if (isInitOperation(response)) {
            return;
        }
        if (isRefreshOperation(response) && (lVar = this.f113905h) != null) {
            lVar.invoke(response);
        }
        if (response.getHasMore() || (aVar = this.f113904g) == null) {
            return;
        }
        aVar.invoke();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public void onFetchInitDone(IResponse initResponse) {
        o.g(initResponse, "initResponse");
        super.onFetchInitDone(initResponse);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.DataStore
    public void setTAG(String str) {
        o.g(str, "<set-?>");
        this.f113903f = str;
    }
}
