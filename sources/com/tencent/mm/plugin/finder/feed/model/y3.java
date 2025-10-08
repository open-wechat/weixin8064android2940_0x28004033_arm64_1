package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes.dex */
public final class y3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveLotteryListLoader f102612d;

    /* renamed from: e */
    public final /* synthetic */ IResponse f102613e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(FinderLiveLotteryListLoader finderLiveLotteryListLoader, IResponse iResponse) {
        super(0);
        this.f102612d = finderLiveLotteryListLoader;
        this.f102613e = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        di5.l lVar = this.f102612d.f101630i;
        if (lVar != null) {
            lVar.invoke(this.f102613e);
        }
        return oh5.f0.f319900a;
    }
}
