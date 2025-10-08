package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.List;

/* loaded from: classes2.dex */
public final class y2 extends com.tencent.mm.plugin.finder.feed.model.internal.h {

    /* renamed from: a */
    public final /* synthetic */ FinderInteractionSearchFeedLoader f102611a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(FinderInteractionSearchFeedLoader finderInteractionSearchFeedLoader) {
        super(finderInteractionSearchFeedLoader, false, 1, null);
        this.f102611a = finderInteractionSearchFeedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeRefresh(IResponse response, di5.l lVar) {
        kotlin.jvm.internal.o.g(response, "response");
        int pullType = response.getPullType();
        s65.q3 q3Var = new s65.q3(pullType);
        if (response.getErrType() == 0 && response.getErrCode() == 0) {
            q3Var.f352590c = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.f8a);
            q3Var.f352589b = 1;
        } else {
            q3Var.f352590c = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.f8x);
            q3Var.f352589b = -1;
        }
        q3Var.f352594g = response.getPullType() != 0;
        q3Var.f352593f = response.getHasMore();
        int i16 = 4;
        if ((pullType == 0 || pullType == 4) && q3Var.f352595h > 0) {
            q3Var.f352590c = null;
        }
        FinderInteractionSearchFeedLoader finderInteractionSearchFeedLoader = this.f102611a;
        com.tencent.mm.sdk.platformtools.m2.j(finderInteractionSearchFeedLoader.getF113903f(), "[onFetchRefreshDone]  reason=" + q3Var, null);
        List incrementList = response.getIncrementList();
        int size = incrementList != null ? incrementList.size() : 0;
        if (response.getHasMore()) {
            if (size <= finderInteractionSearchFeedLoader.getDataList().size()) {
                i16 = 2;
            }
        } else if (finderInteractionSearchFeedLoader.getDataList().size() == 0 || size == 0 || finderInteractionSearchFeedLoader.getDataList().size() <= size) {
            List incrementList2 = response.getIncrementList();
            if (incrementList2 != null && incrementList2.containsAll(ph5.n0.Q0(finderInteractionSearchFeedLoader.getDataList()))) {
                i16 = 6;
            }
        }
        ah0.v.V(new x2(this, new com.tencent.mm.plugin.finder.feed.model.internal.b1(i16, response.getIncrementList(), response.getIsNeedClear(), null, 8, null), q3Var, this.f102611a, lVar, response));
    }
}
