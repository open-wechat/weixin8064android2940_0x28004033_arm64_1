package com.tencent.mm.plugin.finder.assist;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class y4 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ BaseFinderFeed f97200a;

    /* renamed from: b */
    public final /* synthetic */ di5.l f97201b;

    public y4(BaseFinderFeed baseFinderFeed, di5.l lVar) {
        this.f97200a = baseFinderFeed;
        this.f97201b = lVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        String string = wk5.n0.q0(this.f97200a.getFeedObject().getNotShareMsg()).toString();
        z4 z4Var = z4.f97245a;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ObjectStatusRefresher", "[refreshObjectStatus] tips=" + string, null);
        this.f97201b.invoke(z4Var.a(string));
        return oh5.f0.f319900a;
    }
}
