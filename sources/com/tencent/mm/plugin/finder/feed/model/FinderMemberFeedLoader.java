package com.tencent.mm.plugin.finder.feed.model;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderMemberFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "com/tencent/mm/plugin/finder/feed/model/r4", "com/tencent/mm/plugin/finder/feed/model/t4", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderMemberFeedLoader extends BaseFinderFeedLoader {

    /* renamed from: d, reason: collision with root package name */
    public RecyclerView f101646d;

    /* renamed from: e, reason: collision with root package name */
    public final String f101647e;

    /* renamed from: f, reason: collision with root package name */
    public final String f101648f;

    /* renamed from: g, reason: collision with root package name */
    public di5.l f101649g;

    /* renamed from: h, reason: collision with root package name */
    public final int f101650h;

    /* renamed from: i, reason: collision with root package name */
    public final t4 f101651i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMemberFeedLoader(al2 al2Var, String finderUsername, String finderMemberTicket, com.tencent.mm.protobuf.g gVar, int i16) {
        super(al2Var);
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        kotlin.jvm.internal.o.g(finderMemberTicket, "finderMemberTicket");
        this.f101651i = new t4(this);
        this.f101647e = finderUsername;
        this.f101648f = finderMemberTicket;
        setLastBuffer(gVar);
        this.f101650h = i16;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return this.f101651i;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public com.tencent.mm.plugin.finder.feed.model.internal.a0 createDataMerger() {
        return new v4(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public boolean isObservePostEvent() {
        return this.f101650h == 0;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchDone(response);
        if (isInitOperation(response)) {
            return;
        }
        ah0.v.V(new w4(this, response));
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public int remove(long j16, boolean z16) {
        RecyclerView recyclerView;
        int iRemove = super.remove(j16, z16);
        if (iRemove != -1 && (recyclerView = this.f101646d) != null) {
            recyclerView.post(new x4(this));
        }
        return iRemove;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public int supportMemberFeedType() {
        return this.f101650h == 1 ? 0 : 1;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public void updateItem(long j16) {
        super.updateItem(j16);
        RecyclerView recyclerView = this.f101646d;
        if (recyclerView != null) {
            recyclerView.post(new y4(this));
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public BaseFinderFeed updateItem(long j16, long j17) {
        RecyclerView recyclerView;
        BaseFinderFeed baseFinderFeedUpdateItem = super.updateItem(j16, j17);
        if (baseFinderFeedUpdateItem != null && (recyclerView = this.f101646d) != null) {
            recyclerView.post(new z4(this));
        }
        return baseFinderFeedUpdateItem;
    }
}
