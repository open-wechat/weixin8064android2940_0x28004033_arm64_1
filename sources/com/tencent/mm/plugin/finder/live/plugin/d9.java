package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class d9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e9 f106348d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d9(e9 e9Var) {
        super(0);
        this.f106348d = e9Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new com.tencent.mm.sdk.platformtools.e4("LiveAnchorPauseRecovery::Timer", (com.tencent.mm.sdk.platformtools.d4) new c9(this.f106348d), true);
    }
}
