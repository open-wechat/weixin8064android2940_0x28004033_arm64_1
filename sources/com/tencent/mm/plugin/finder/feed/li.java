package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class li extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mi f101434d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public li(mi miVar) {
        super(1);
        this.f101434d = miVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        mi miVar = this.f101434d;
        l0 l0Var = miVar.f103031e;
        kotlin.jvm.internal.o.e(l0Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.FinderLoaderFeedUIContract.Presenter");
        ((ji) l0Var).m0();
        RefreshLoadMoreLayout.T(miVar.l(), 0, false, null, 7, null);
        return oh5.f0.f319900a;
    }
}
