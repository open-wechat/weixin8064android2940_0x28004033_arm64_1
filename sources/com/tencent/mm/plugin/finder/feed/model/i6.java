package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class i6 extends com.tencent.mm.plugin.finder.feed.model.internal.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderProfileDraftLoader f102081a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i6(FinderProfileDraftLoader finderProfileDraftLoader) {
        super(finderProfileDraftLoader, false, 1, null);
        this.f102081a = finderProfileDraftLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeRefresh(IResponse response, di5.l lVar) {
        kotlin.jvm.internal.o.g(response, "response");
        ah0.v.V(new h6(this, new com.tencent.mm.plugin.finder.feed.model.internal.b1(7, response.getIncrementList(), false, null, 12, null), new s65.q3(0), this.f102081a, lVar, response));
    }
}
