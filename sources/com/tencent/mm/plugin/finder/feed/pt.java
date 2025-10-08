package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class pt extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tt f102902d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pt(tt ttVar) {
        super(0);
        this.f102902d = ttVar;
    }

    @Override // di5.a
    public Object invoke() {
        qr qrVar = this.f102902d.f103255e;
        kotlin.jvm.internal.o.e(qrVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.FinderTimelineLbsPresenter");
        ((lt) qrVar).f101456i.requestRefresh();
        return oh5.f0.f319900a;
    }
}
