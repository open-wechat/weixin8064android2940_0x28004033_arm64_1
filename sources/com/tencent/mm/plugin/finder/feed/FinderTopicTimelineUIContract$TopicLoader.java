package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.List;
import kotlin.Metadata;
import wq4.al2;
import wq4.vb5;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/finder/feed/FinderTopicTimelineUIContract$TopicLoader", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public abstract class FinderTopicTimelineUIContract$TopicLoader extends BaseFinderFeedLoader {

    /* renamed from: d */
    public boolean f100352d;

    /* renamed from: e */
    public boolean f100353e;

    /* renamed from: f */
    public di5.a f100354f;

    /* renamed from: g */
    public di5.l f100355g;

    /* renamed from: h */
    public di5.l f100356h;

    /* renamed from: i */
    public long f100357i;

    /* renamed from: m */
    public vb5 f100358m;

    /* renamed from: n */
    public String f100359n;

    public FinderTopicTimelineUIContract$TopicLoader() {
        this(null);
    }

    public boolean c(IResponse response) {
        kotlin.jvm.internal.o.g(response, "response");
        return !response.getHasMore();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        di5.a aVar;
        di5.l lVar;
        di5.l lVar2;
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchDone(response);
        y42.i0 i0Var = (y42.i0) d05.u.f207372a.e(pp2.f5.class).a(y42.i0.class);
        List incrementList = response.getIncrementList();
        al2 contextObj = getContextObj();
        i0Var.S3(incrementList, contextObj != null ? contextObj.getInteger(5) : 0);
        if (isInitOperation(response)) {
            return;
        }
        if (response.getPullType() == 19 && (lVar2 = this.f100355g) != null) {
            lVar2.invoke(response);
        }
        if (response.getPullType() == 0 && (lVar = this.f100356h) != null) {
            lVar.invoke(response);
        }
        if (c(response) && (aVar = this.f100354f) != null) {
            aVar.invoke();
        }
        if (response.getPullType() == 2) {
            this.f100353e = response.getHasMore();
        } else if (response.getPullType() == 19) {
            this.f100352d = response.getHasMore();
        }
    }

    public FinderTopicTimelineUIContract$TopicLoader(al2 al2Var) {
        super(al2Var);
        this.f100352d = true;
        this.f100353e = true;
    }
}
