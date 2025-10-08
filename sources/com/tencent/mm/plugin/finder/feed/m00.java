package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class m00 extends com.tencent.mm.plugin.finder.feed.model.internal.h {

    /* renamed from: a */
    public final /* synthetic */ FinderTopicTimelineUIContract$Loader f101478a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m00(FinderTopicTimelineUIContract$Loader finderTopicTimelineUIContract$Loader) {
        super(finderTopicTimelineUIContract$Loader, false, 1, null);
        this.f101478a = finderTopicTimelineUIContract$Loader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeRefresh(IResponse response, di5.l lVar) {
        kotlin.jvm.internal.o.g(response, "response");
        s65.q3 q3Var = new s65.q3(0);
        if (response.getErrType() == 0 && response.getErrCode() == 0) {
            q3Var.f352589b = 1;
        } else {
            q3Var.f352589b = -1;
        }
        if ((response instanceof j00) && this.f101478a.f100328o == 5) {
            q3Var.f352592e = ((j00) response).f101158a;
        }
        ah0.v.V(new l00(this, new com.tencent.mm.plugin.finder.feed.model.internal.b1(response.getHasMore() ? 2 : 6, response.getIncrementList(), false, null, 12, null), q3Var, this.f101478a, lVar, response));
    }
}
