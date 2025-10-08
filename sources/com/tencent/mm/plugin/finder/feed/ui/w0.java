package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes9.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderAppPushRouteProxyUI f104836d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(FinderAppPushRouteProxyUI finderAppPushRouteProxyUI) {
        super(0);
        this.f104836d = finderAppPushRouteProxyUI;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f104836d.getIntent().getStringExtra("KEY_OBJECT_NONCE_ID");
    }
}
