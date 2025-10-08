package com.tencent.mm.plugin.finder.feed.model;

import android.content.Context;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderColumnFeedListLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "com/tencent/mm/plugin/finder/feed/model/u", "com/tencent/mm/plugin/finder/feed/model/v", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderColumnFeedListLoader extends BaseFinderFeedLoader {

    /* renamed from: d, reason: collision with root package name */
    public final String f101528d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f101529e;

    /* renamed from: f, reason: collision with root package name */
    public di5.l f101530f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FinderColumnFeedListLoader(Context context, al2 al2Var, String feedVMKey) {
        super(al2Var);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feedVMKey, "feedVMKey");
        this.f101528d = feedVMKey;
        this.f101529e = new Object();
        com.tencent.mm.sdk.platformtools.m2.j(getB(), "FinderGlobalVMStore getViewModel init:".concat(feedVMKey), null);
        to2.s sVar = (to2.s) to2.d0.f366182a.a(feedVMKey, to2.s.class, null);
        if (sVar != null) {
            sVar.f366370s.observe((androidx.lifecycle.y) context, new t(this));
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        String b16 = getB();
        StringBuilder sb6 = new StringBuilder("FinderGlobalVMStore getViewModel createDataFetch:");
        String str = this.f101528d;
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j(b16, sb6.toString(), null);
        return new u(this, (to2.s) to2.d0.f366182a.a(str, to2.s.class, null));
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        di5.l lVar;
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchDone(response);
        if (isInitOperation(response) || (lVar = this.f101530f) == null) {
            return;
        }
        lVar.invoke(response);
    }
}
