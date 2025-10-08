package com.tencent.mm.plugin.finder.feed;

import kotlin.Metadata;
import wq4.a72;
import wq4.al2;
import wq4.hm2;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/plugin/finder/feed/FinderTopicTimelineUIContract$Loader", "Lcom/tencent/mm/plugin/finder/feed/FinderTopicTimelineUIContract$TopicLoader;", "com/tencent/mm/plugin/finder/feed/j00", "com/tencent/mm/plugin/finder/feed/k00", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderTopicTimelineUIContract$Loader extends FinderTopicTimelineUIContract$TopicLoader {
    public com.tencent.mm.protobuf.g A;
    public String B;

    /* renamed from: o, reason: collision with root package name */
    public final int f100328o;

    /* renamed from: p, reason: collision with root package name */
    public final String f100329p;

    /* renamed from: q, reason: collision with root package name */
    public final long f100330q;

    /* renamed from: r, reason: collision with root package name */
    public final a72 f100331r;

    /* renamed from: s, reason: collision with root package name */
    public final hm2 f100332s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f100333t;

    /* renamed from: u, reason: collision with root package name */
    public final String f100334u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f100335v;

    /* renamed from: w, reason: collision with root package name */
    public final com.tencent.mm.protobuf.g f100336w;

    /* renamed from: x, reason: collision with root package name */
    public long f100337x;

    /* renamed from: y, reason: collision with root package name */
    public final String f100338y;

    /* renamed from: z, reason: collision with root package name */
    public int f100339z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderTopicTimelineUIContract$Loader(int i16, String topic, long j16, a72 location, hm2 hm2Var, al2 al2Var, boolean z16, String str, boolean z17, com.tencent.mm.protobuf.g gVar) {
        super(al2Var);
        kotlin.jvm.internal.o.g(topic, "topic");
        kotlin.jvm.internal.o.g(location, "location");
        this.f100328o = i16;
        this.f100329p = topic;
        this.f100330q = j16;
        this.f100331r = location;
        this.f100332s = hm2Var;
        this.f100333t = z16;
        this.f100334u = str;
        this.f100335v = z17;
        this.f100336w = gVar;
        this.f100338y = "";
        this.B = "Finder.FinderTopicTimelineLoader";
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return new k00(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public com.tencent.mm.plugin.finder.feed.model.internal.a0 createDataMerger() {
        return new m00(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.DataStore
    /* renamed from: getTAG, reason: from getter */
    public String getB() {
        return this.B;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.DataStore
    public void setTAG(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.B = str;
    }
}
