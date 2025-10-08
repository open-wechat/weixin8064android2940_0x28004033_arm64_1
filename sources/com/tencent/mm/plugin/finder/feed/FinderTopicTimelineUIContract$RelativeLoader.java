package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import wq4.al2;
import wq4.ss0;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/plugin/finder/feed/FinderTopicTimelineUIContract$RelativeLoader", "Lcom/tencent/mm/plugin/finder/feed/FinderTopicTimelineUIContract$TopicLoader;", "com/tencent/mm/plugin/finder/feed/v00", "com/tencent/mm/plugin/finder/feed/w00", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderTopicTimelineUIContract$RelativeLoader extends FinderTopicTimelineUIContract$TopicLoader {

    /* renamed from: o, reason: collision with root package name */
    public final long f100342o;

    /* renamed from: p, reason: collision with root package name */
    public final String f100343p;

    /* renamed from: q, reason: collision with root package name */
    public final ss0 f100344q;

    /* renamed from: r, reason: collision with root package name */
    public final int f100345r;

    /* renamed from: s, reason: collision with root package name */
    public final int f100346s;

    /* renamed from: t, reason: collision with root package name */
    public final String f100347t;

    /* renamed from: u, reason: collision with root package name */
    public final String f100348u;

    /* renamed from: v, reason: collision with root package name */
    public final String f100349v;

    /* renamed from: w, reason: collision with root package name */
    public final com.tencent.mm.protobuf.g f100350w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f100351x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderTopicTimelineUIContract$RelativeLoader(long j16, String objectNonceId, ss0 ss0Var, int i16, int i17, String fromUsername, String toUsername, String sessionId, al2 al2Var, boolean z16, boolean z17, com.tencent.mm.protobuf.g gVar) {
        super(al2Var);
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        kotlin.jvm.internal.o.g(fromUsername, "fromUsername");
        kotlin.jvm.internal.o.g(toUsername, "toUsername");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        this.f100342o = j16;
        this.f100343p = objectNonceId;
        this.f100344q = ss0Var;
        this.f100345r = i16;
        this.f100346s = i17;
        this.f100347t = fromUsername;
        this.f100348u = toUsername;
        this.f100349v = sessionId;
        this.f100350w = gVar;
        this.f100352d = z16;
        this.f100353e = z17;
        this.f100351x = true;
    }

    @Override // com.tencent.mm.plugin.finder.feed.FinderTopicTimelineUIContract$TopicLoader
    public boolean c(IResponse response) {
        kotlin.jvm.internal.o.g(response, "response");
        return !response.getHasMore() && response.getPullType() == 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return new w00(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public com.tencent.mm.plugin.finder.feed.model.internal.a0 createDataMerger() {
        return new y00(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.FinderTopicTimelineUIContract$TopicLoader, com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        String strE0;
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchDone(response);
        String b16 = getB();
        StringBuilder sb6 = new StringBuilder("onFetchDone pullType=");
        sb6.append(response.getPullType());
        sb6.append(" hasMore=");
        sb6.append(response.getHasMore());
        sb6.append(" objList=[");
        List<sf2.j5> incrementList = response.getIncrementList();
        if (incrementList != null) {
            ArrayList arrayList = new ArrayList(ph5.d0.q(incrementList, 10));
            for (sf2.j5 j5Var : incrementList) {
                arrayList.add(j5Var instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var : null);
            }
            strE0 = ph5.n0.e0(arrayList, null, null, null, 0, null, z00.f105351d, 31, null);
        } else {
            strE0 = null;
        }
        sb6.append(strE0);
        sb6.append(']');
        com.tencent.mm.sdk.platformtools.m2.j(b16, sb6.toString(), null);
        if (response.getPullType() == 19) {
            this.f100351x = true;
        }
    }
}
