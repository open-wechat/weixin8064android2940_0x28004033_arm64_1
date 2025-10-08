package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class m2 extends com.tencent.mm.plugin.finder.feed.model.internal.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderFriendLikeLoader f102300a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(FinderFriendLikeLoader finderFriendLikeLoader) {
        super(finderFriendLikeLoader, false, 1, null);
        this.f102300a = finderFriendLikeLoader;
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
        if ((pullType == 0 || pullType == 4) && q3Var.f352595h > 0) {
            q3Var.f352590c = null;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f102300a.getB(), "[onFetchRefreshDone]  reason=" + q3Var, null);
        ah0.v.V(new l2(this, new com.tencent.mm.plugin.finder.feed.model.internal.b1(7, response.getIncrementList(), response.getIsNeedClear(), null, 8, null), q3Var, this.f102300a, lVar, response));
    }
}
