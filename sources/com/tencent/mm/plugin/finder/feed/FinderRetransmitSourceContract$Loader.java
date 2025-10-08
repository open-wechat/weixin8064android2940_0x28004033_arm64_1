package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002\u00a8\u0006\u0003"}, d2 = {"com/tencent/mm/plugin/finder/feed/FinderRetransmitSourceContract$Loader", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "com/tencent/mm/plugin/finder/feed/fq", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderRetransmitSourceContract$Loader extends BaseFinderFeedLoader {

    /* renamed from: d */
    public final String f100307d;

    /* renamed from: e */
    public final long f100308e;

    /* renamed from: f */
    public final String f100309f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderRetransmitSourceContract$Loader(String targetUsername, long j16, String refObjectNonceId, com.tencent.mm.plugin.finder.feed.model.internal.m0 scene, al2 al2Var) {
        super(al2Var);
        kotlin.jvm.internal.o.g(targetUsername, "targetUsername");
        kotlin.jvm.internal.o.g(refObjectNonceId, "refObjectNonceId");
        kotlin.jvm.internal.o.g(scene, "scene");
        this.f100307d = targetUsername;
        this.f100308e = j16;
        this.f100309f = refObjectNonceId;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return new fq(this);
    }
}
