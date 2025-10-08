package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class l5 extends com.tencent.mm.plugin.finder.feed.model.internal.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderMixAllFeedLoader f102277a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5(FinderMixAllFeedLoader finderMixAllFeedLoader) {
        super(finderMixAllFeedLoader, false, 1, null);
        this.f102277a = finderMixAllFeedLoader;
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
        FinderMixAllFeedLoader finderMixAllFeedLoader = this.f102277a;
        com.tencent.mm.sdk.platformtools.m2.j(finderMixAllFeedLoader.getB(), "FinderMixAllFeedLoader_" + finderMixAllFeedLoader.f101666e + '_' + finderMixAllFeedLoader.f101667f + " [onFetchRefreshDone] reason=" + q3Var + " dataList(" + finderMixAllFeedLoader.getDataList().hashCode() + ") size=" + finderMixAllFeedLoader.getDataList().size(), null);
        List incrementList = response.getIncrementList();
        int size = incrementList != null ? incrementList.size() : 0;
        if (response.getHasMore()) {
            if (size <= finderMixAllFeedLoader.getDataList().size()) {
                i16 = 2;
            }
        } else if (finderMixAllFeedLoader.getDataList().size() == 0 || size == 0 || finderMixAllFeedLoader.getDataList().size() <= size) {
            i16 = 6;
        }
        ah0.v.V(new k5(this, new com.tencent.mm.plugin.finder.feed.model.internal.b1(i16, response.getIncrementList(), response.getIsNeedClear(), null, 8, null), q3Var, this.f102277a, lVar, response));
        String b16 = finderMixAllFeedLoader.getB();
        StringBuilder sb6 = new StringBuilder("FinderMixAllFeedLoader_");
        sb6.append(finderMixAllFeedLoader.f101666e);
        sb6.append('_');
        sb6.append(finderMixAllFeedLoader.f101667f);
        sb6.append(" mergeRefresh dataList(");
        sb6.append(finderMixAllFeedLoader.getDataList().hashCode());
        sb6.append(") size=");
        sb6.append(finderMixAllFeedLoader.getDataList().size());
        sb6.append(' ');
        AbstractCollection<sf2.j5> dataList = finderMixAllFeedLoader.getDataList();
        ArrayList arrayList = new ArrayList(ph5.d0.q(dataList, 10));
        for (sf2.j5 j5Var : dataList) {
            arrayList.add("type=" + j5Var.h() + ",id=" + j5Var.getItemId());
        }
        sb6.append(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j(b16, sb6.toString(), null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h
    public boolean sameFeed(com.tencent.mm.plugin.finder.feed.model.internal.r0 r0Var, com.tencent.mm.plugin.finder.feed.model.internal.r0 r0Var2) {
        sf2.j5 existFeed = (sf2.j5) r0Var;
        sf2.j5 compareFeed = (sf2.j5) r0Var2;
        kotlin.jvm.internal.o.g(existFeed, "existFeed");
        kotlin.jvm.internal.o.g(compareFeed, "compareFeed");
        if (!(existFeed instanceof sf2.a0) || !(compareFeed instanceof sf2.a0) || existFeed.d(compareFeed) != 0) {
            return false;
        }
        FinderMixAllFeedLoader finderMixAllFeedLoader = this.f102277a;
        com.tencent.mm.sdk.platformtools.m2.j(finderMixAllFeedLoader.getB(), "FinderMixAllFeedLoader_" + finderMixAllFeedLoader.f101666e + '_' + finderMixAllFeedLoader.f101667f + " sameFeed existFeed=" + ah0.v.t(existFeed.getItemId()) + ",compareFeed=" + ah0.v.t(compareFeed.getItemId()) + " when merge", null);
        return true;
    }
}
