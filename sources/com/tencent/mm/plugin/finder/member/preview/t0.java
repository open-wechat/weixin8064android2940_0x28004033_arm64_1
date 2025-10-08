package com.tencent.mm.plugin.finder.member.preview;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.internal.b1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import s65.q3;

/* loaded from: classes2.dex */
public final class t0 extends com.tencent.mm.plugin.finder.feed.model.internal.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderPreviewFeedListLoader f114361a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(FinderPreviewFeedListLoader finderPreviewFeedListLoader) {
        super(finderPreviewFeedListLoader, false, 1, null);
        this.f114361a = finderPreviewFeedListLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeRefresh(IResponse response, di5.l lVar) {
        kotlin.jvm.internal.o.g(response, "response");
        int pullType = response.getPullType();
        q3 q3Var = new q3(pullType);
        if (response.getErrType() == 0 && response.getErrCode() == 0) {
            q3Var.f352590c = a3.f181960a.getResources().getString(R.string.f8a);
            q3Var.f352589b = 1;
        } else {
            q3Var.f352590c = a3.f181960a.getResources().getString(R.string.f8x);
            q3Var.f352589b = -1;
        }
        q3Var.f352594g = response.getPullType() != 0;
        q3Var.f352593f = response.getHasMore();
        int i16 = 4;
        if ((pullType == 0 || pullType == 4) && q3Var.f352595h > 0) {
            q3Var.f352590c = null;
        }
        FinderPreviewFeedListLoader finderPreviewFeedListLoader = this.f114361a;
        m2.j(finderPreviewFeedListLoader.getB(), "[onFetchRefreshDone]  reason=" + q3Var, null);
        List incrementList = response.getIncrementList();
        int size = incrementList != null ? incrementList.size() : 0;
        if (response.getHasMore()) {
            if (size <= finderPreviewFeedListLoader.getDataList().size()) {
                i16 = 2;
            }
        } else if (finderPreviewFeedListLoader.getDataList().size() == 0 || size == 0 || finderPreviewFeedListLoader.getDataList().size() <= size) {
            List incrementList2 = response.getIncrementList();
            if (incrementList2 != null && incrementList2.containsAll(ph5.n0.Q0(finderPreviewFeedListLoader.getDataList()))) {
                i16 = 6;
            }
        }
        ah0.v.V(new s0(this, new b1(i16, response.getIncrementList(), response.getIsNeedClear(), null, 8, null), q3Var, this.f114361a, lVar, response));
    }
}
