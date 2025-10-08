package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.Iterator;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderLikedFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "com/tencent/mm/plugin/finder/feed/model/p3", "com/tencent/mm/plugin/finder/feed/model/q3", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderLikedFeedLoader extends BaseFinderFeedLoader {

    /* renamed from: d */
    public final boolean f101614d;

    /* renamed from: e */
    public int f101615e;

    /* renamed from: f */
    public boolean f101616f;

    /* renamed from: g */
    public di5.a f101617g;

    /* renamed from: h */
    public di5.l f101618h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLikedFeedLoader(boolean z16, com.tencent.mm.plugin.finder.feed.model.internal.m0 scene, al2 al2Var) {
        super(al2Var);
        kotlin.jvm.internal.o.g(scene, "scene");
        this.f101614d = z16;
        this.f101616f = true;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return new p3(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public com.tencent.mm.plugin.finder.feed.model.internal.a0 createDataMerger() {
        return new s3(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public int getPageName() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        di5.a aVar;
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchDone(response);
        if (isInitOperation(response)) {
            return;
        }
        this.f101616f = response.getHasMore();
        if (!(2 == response.getPullType()) || response.getHasMore() || (aVar = this.f101617g) == null) {
            return;
        }
        aVar.invoke();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public void onFetchRefreshDone(IResponse response) {
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchRefreshDone(response);
        if (response instanceof q3) {
            this.f101615e = ((q3) response).f102412a;
            di5.l lVar = this.f101618h;
            if (lVar != null) {
                lVar.invoke(response);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public int remove(long j16, boolean z16) {
        Object next;
        Iterator it = getDataList().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((sf2.j5) next).getItemId() == j16) {
                break;
            }
        }
        sf2.j5 j5Var = (sf2.j5) next;
        if (!this.f101614d) {
            if (j5Var != null && j5Var.h() == 9) {
                return -1;
            }
        }
        return super.remove(j16, z16);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public int removeByLocalId(long j16, boolean z16) {
        Object next;
        Iterator it = getDataList().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((sf2.j5) next).getItemId() == j16) {
                break;
            }
        }
        sf2.j5 j5Var = (sf2.j5) next;
        if (!this.f101614d) {
            if (j5Var != null && j5Var.h() == 9) {
                return -1;
            }
        }
        return super.removeByLocalId(j16, z16);
    }
}
