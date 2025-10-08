package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class ms extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qs f102655d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ms(qs qsVar) {
        super(0);
        this.f102655d = qsVar;
    }

    @Override // di5.a
    public Object invoke() {
        qr qrVar = this.f102655d.f102999e;
        kotlin.jvm.internal.o.e(qrVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.FinderTimelineLbsMixPresenter");
        ((js) qrVar).f().requestRefresh();
        return oh5.f0.f319900a;
    }
}
