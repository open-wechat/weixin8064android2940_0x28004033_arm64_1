package com.tencent.mm.plugin.finder.feed.model;

import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderFloatBallDetailLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "com/tencent/mm/plugin/finder/feed/model/c2", "com/tencent/mm/plugin/finder/feed/model/d2", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFloatBallDetailLoader extends BaseFinderFeedLoader {

    /* renamed from: d, reason: collision with root package name */
    public long f101586d;

    /* renamed from: e, reason: collision with root package name */
    public String f101587e;

    /* renamed from: f, reason: collision with root package name */
    public di5.p f101588f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFloatBallDetailLoader(al2 contextObj) {
        super(contextObj);
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        this.f101587e = "";
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return new c2(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public com.tencent.mm.plugin.finder.feed.model.internal.a0 createDataMerger() {
        return new f2(this);
    }
}
