package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class l4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveWecoinHotLoader f102275d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ IResponse f102276e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4(FinderLiveWecoinHotLoader finderLiveWecoinHotLoader, IResponse iResponse) {
        super(0);
        this.f102275d = finderLiveWecoinHotLoader;
        this.f102276e = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        di5.l lVar = this.f102275d.f101639i;
        if (lVar != null) {
            lVar.invoke(this.f102276e);
        }
        return oh5.f0.f319900a;
    }
}
