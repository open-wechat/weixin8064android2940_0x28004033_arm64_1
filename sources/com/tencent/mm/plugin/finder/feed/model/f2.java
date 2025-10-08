package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class f2 extends com.tencent.mm.plugin.finder.feed.model.internal.h {

    /* renamed from: a */
    public final /* synthetic */ FinderFloatBallDetailLoader f101986a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(FinderFloatBallDetailLoader finderFloatBallDetailLoader) {
        super(finderFloatBallDetailLoader, false, 1, null);
        this.f101986a = finderFloatBallDetailLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeRefresh(IResponse response, di5.l lVar) {
        kotlin.jvm.internal.o.g(response, "response");
        if (!(response instanceof d2)) {
            super.mergeRefresh(response, lVar);
            return;
        }
        if (response.getIncrementList() == null) {
            response.setIncrementList(ph5.p0.f327427d);
        }
        ah0.v.V(new e2(this.f101986a, response, lVar));
    }
}
