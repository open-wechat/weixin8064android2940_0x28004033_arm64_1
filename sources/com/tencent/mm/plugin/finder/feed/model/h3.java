package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class h3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ IResponse f102044d;

    /* renamed from: e */
    public final /* synthetic */ FinderLbsLoader f102045e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(IResponse iResponse, FinderLbsLoader finderLbsLoader) {
        super(0);
        this.f102044d = iResponse;
        this.f102045e = finderLbsLoader;
    }

    @Override // di5.a
    public Object invoke() {
        di5.l lVar;
        IResponse iResponse = this.f102044d;
        if (!iResponse.getHasMore() && (lVar = this.f102045e.f101609d) != null) {
            lVar.invoke(iResponse);
        }
        return oh5.f0.f319900a;
    }
}
