package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes9.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderAppPushRouteProxyUI f104493d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(FinderAppPushRouteProxyUI finderAppPushRouteProxyUI) {
        super(0);
        this.f104493d = finderAppPushRouteProxyUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Long.valueOf(this.f104493d.getIntent().getLongExtra("KEY_PUSH_CTRL_FLAG", 0L));
    }
}
