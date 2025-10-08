package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes.dex */
public final class v3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveLotteryHistoryLoader f102532d;

    /* renamed from: e */
    public final /* synthetic */ IResponse f102533e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3(FinderLiveLotteryHistoryLoader finderLiveLotteryHistoryLoader, IResponse iResponse) {
        super(0);
        this.f102532d = finderLiveLotteryHistoryLoader;
        this.f102533e = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        di5.l lVar = this.f102532d.f101623h;
        if (lVar != null) {
            lVar.invoke(this.f102533e);
        }
        return oh5.f0.f319900a;
    }
}
