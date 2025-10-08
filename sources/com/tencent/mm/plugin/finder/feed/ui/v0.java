package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes9.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderAppPushRouteProxyUI f104804d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(FinderAppPushRouteProxyUI finderAppPushRouteProxyUI) {
        super(0);
        this.f104804d = finderAppPushRouteProxyUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f104804d.getIntent().getIntExtra("KEY_JUMP_TYPE_CODE", 0));
    }
}
