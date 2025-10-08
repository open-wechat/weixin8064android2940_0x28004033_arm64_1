package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes9.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderAppPushRouteProxyUI f104578d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(FinderAppPushRouteProxyUI finderAppPushRouteProxyUI) {
        super(0);
        this.f104578d = finderAppPushRouteProxyUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f104578d.getIntent().getIntExtra("KEY_PUSH_RETURN_TO", 0));
    }
}
