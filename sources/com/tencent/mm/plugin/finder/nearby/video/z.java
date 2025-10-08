package com.tencent.mm.plugin.finder.nearby.video;

import oh5.f0;

/* loaded from: classes9.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f115290d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(d0 d0Var) {
        super(0);
        this.f115290d = d0Var;
    }

    @Override // di5.a
    public Object invoke() {
        a aVar = this.f115290d.f115240f;
        kotlin.jvm.internal.o.e(aVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.nearby.video.NearbyVideoPresenter");
        ((NearbyVideoPresenter) aVar).getFeedLoader().requestRefresh();
        return f0.f319900a;
    }
}
