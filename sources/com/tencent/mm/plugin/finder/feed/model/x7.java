package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.List;

/* loaded from: classes2.dex */
public final class x7 extends com.tencent.mm.plugin.finder.feed.model.internal.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderRingtoneTimelineLoader f102594a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x7(FinderRingtoneTimelineLoader finderRingtoneTimelineLoader) {
        super(finderRingtoneTimelineLoader, false, 1, null);
        this.f102594a = finderRingtoneTimelineLoader;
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
        FinderRingtoneTimelineLoader finderRingtoneTimelineLoader = this.f102594a;
        com.tencent.mm.sdk.platformtools.m2.j(finderRingtoneTimelineLoader.getB(), "[onFetchRefreshDone]  reason=" + q3Var, null);
        List incrementList = response.getIncrementList();
        int size = incrementList != null ? incrementList.size() : 0;
        if (response.getHasMore()) {
            if (size <= finderRingtoneTimelineLoader.getDataList().size()) {
                i16 = 2;
            }
        } else if (finderRingtoneTimelineLoader.getDataList().size() == 0 || size == 0 || finderRingtoneTimelineLoader.getDataList().size() <= size) {
            List incrementList2 = response.getIncrementList();
            if (incrementList2 != null && incrementList2.isEmpty()) {
                i16 = 7;
            } else {
                List incrementList3 = response.getIncrementList();
                if (incrementList3 != null && incrementList3.containsAll(ph5.n0.Q0(finderRingtoneTimelineLoader.getDataList()))) {
                    i16 = 6;
                }
            }
        }
        ah0.v.V(new w7(this, new com.tencent.mm.plugin.finder.feed.model.internal.b1(i16, response.getIncrementList(), response.getIsNeedClear(), null, 8, null), q3Var, this.f102594a, lVar, response));
    }
}
