package com.tencent.mm.plugin.finder.feed.model.internal;

/* loaded from: classes2.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ BaseFeedLoader f102099d;

    /* renamed from: e */
    public final /* synthetic */ IResponse f102100e;

    /* renamed from: f */
    public final /* synthetic */ di5.l f102101f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(BaseFeedLoader baseFeedLoader, IResponse iResponse, di5.l lVar) {
        super(0);
        this.f102099d = baseFeedLoader;
        this.f102100e = iResponse;
        this.f102101f = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        a0 merger = this.f102099d.getMerger();
        IResponse iResponse = this.f102100e;
        a0.mergeDataAndNotify$default(merger, 3, iResponse.getIncrementList(), true, null, 8, null);
        di5.l lVar = this.f102101f;
        if (lVar != null) {
            lVar.invoke(iResponse);
        }
        return oh5.f0.f319900a;
    }
}
