package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes9.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAppPushRouteProxyUI f104947d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(FinderAppPushRouteProxyUI finderAppPushRouteProxyUI) {
        super(0);
        this.f104947d = finderAppPushRouteProxyUI;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f104947d.getIntent().getStringExtra("KEY_REPORT_EXT_INFO");
    }
}
