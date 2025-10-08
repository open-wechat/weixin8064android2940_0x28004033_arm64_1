package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes9.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAppPushRouteProxyUI f103990d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(FinderAppPushRouteProxyUI finderAppPushRouteProxyUI) {
        super(0);
        this.f103990d = finderAppPushRouteProxyUI;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f103990d.getIntent().getStringExtra("KEY_TASK_ID");
    }
}
