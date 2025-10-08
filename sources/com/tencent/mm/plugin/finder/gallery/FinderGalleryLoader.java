package com.tencent.mm.plugin.finder.gallery;

import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import wq4.al2;
import wq4.py0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/gallery/FinderGalleryLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "com/tencent/mm/plugin/finder/gallery/r", "com/tencent/mm/plugin/finder/gallery/s", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class FinderGalleryLoader extends BaseFinderFeedLoader {

    /* renamed from: d */
    public final py0 f105502d;

    /* renamed from: e */
    public final boolean f105503e;

    /* renamed from: f */
    public di5.l f105504f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderGalleryLoader(py0 cgiParams, al2 al2Var, boolean z16) {
        super(al2Var);
        kotlin.jvm.internal.o.g(cgiParams, "cgiParams");
        this.f105502d = cgiParams;
        this.f105503e = z16;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return new r(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public com.tencent.mm.plugin.finder.feed.model.internal.a0 createDataMerger() {
        return new u(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public int getPageName() {
        return 10;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public boolean isObservePostEvent() {
        return this.f105502d.getInteger(0) == 5;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        kotlin.jvm.internal.o.g(response, "response");
        FinderObject finderObject = (FinderObject) this.f105502d.getCustom(3);
        if (isRefreshOperation(response) && finderObject != null) {
            BaseFinderFeed baseFinderFeedP = dl2.t.f214868a.p(FinderItem.Companion.a(finderObject, 256));
            baseFinderFeedP.S0(true);
            List incrementList = response.getIncrementList();
            ArrayList arrayList = incrementList instanceof ArrayList ? (ArrayList) incrementList : null;
            if (arrayList != null) {
                arrayList.add(0, baseFinderFeedP);
            }
        }
        super.onFetchDone(response);
        if (isInitOperation(response)) {
            return;
        }
        response.getHasMore();
        di5.l lVar = this.f105504f;
        if (lVar != null) {
            lVar.invoke(response);
        }
    }
}
