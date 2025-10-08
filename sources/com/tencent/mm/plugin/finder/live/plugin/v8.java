package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class v8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ w8 f108650d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v8(w8 w8Var) {
        super(0);
        this.f108650d = w8Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new com.tencent.mm.sdk.platformtools.e4("LiveAnchorPause::Timer", (com.tencent.mm.sdk.platformtools.d4) new u8(this.f108650d), true);
    }
}
