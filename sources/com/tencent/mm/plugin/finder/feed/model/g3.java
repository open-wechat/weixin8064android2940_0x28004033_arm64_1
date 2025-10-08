package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class g3 extends com.tencent.mm.plugin.finder.feed.model.internal.h {

    /* renamed from: a */
    public final /* synthetic */ FinderLbsLoader f102015a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(FinderLbsLoader finderLbsLoader) {
        super(finderLbsLoader, false, 1, null);
        this.f102015a = finderLbsLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeRefresh(IResponse response, di5.l lVar) {
        kotlin.jvm.internal.o.g(response, "response");
        s65.q3 q3Var = new s65.q3(0);
        if (response.getErrType() == 0 && response.getErrCode() == 0) {
            q3Var.f352589b = 1;
        } else {
            q3Var.f352590c = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.f8f);
            q3Var.f352589b = -1;
        }
        q3Var.f352594g = response.getPullType() != 0;
        q3Var.f352593f = response.getHasMore();
        if (q3Var.f352595h > 0 || this.f102015a.getDataListJustForAdapter().size() <= 0) {
            q3Var.f352590c = null;
        } else {
            q3Var.f352590c = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.f8h);
        }
        ah0.v.V(new f3(this, new com.tencent.mm.plugin.finder.feed.model.internal.b1(4, response.getIncrementList(), false, null, 12, null), q3Var, this.f102015a, lVar, response));
    }
}
