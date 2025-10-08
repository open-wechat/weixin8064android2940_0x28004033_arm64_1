package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes9.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAppPushRouteProxyUI f104906d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(FinderAppPushRouteProxyUI finderAppPushRouteProxyUI) {
        super(0);
        this.f104906d = finderAppPushRouteProxyUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f104906d.getIntent().getIntExtra("KEY_PUSH_LEVEL", 0));
    }
}
