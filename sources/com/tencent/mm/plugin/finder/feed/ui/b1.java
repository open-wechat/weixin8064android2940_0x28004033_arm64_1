package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes9.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAppPushRouteProxyUI f103951d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(FinderAppPushRouteProxyUI finderAppPushRouteProxyUI) {
        super(0);
        this.f103951d = finderAppPushRouteProxyUI;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f103951d.getIntent().getStringExtra("KEY_UDF_KV");
    }
}
