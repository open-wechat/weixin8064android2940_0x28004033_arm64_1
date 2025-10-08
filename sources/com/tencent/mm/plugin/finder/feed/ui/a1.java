package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes9.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderAppPushRouteProxyUI f103916d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(FinderAppPushRouteProxyUI finderAppPushRouteProxyUI) {
        super(0);
        this.f103916d = finderAppPushRouteProxyUI;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f103916d.getIntent().getStringExtra("KEY_SESSION_ID");
    }
}
