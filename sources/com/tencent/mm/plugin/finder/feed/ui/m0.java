package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes9.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderAppPushRouteProxyUI f104522d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(FinderAppPushRouteProxyUI finderAppPushRouteProxyUI) {
        super(0);
        this.f104522d = finderAppPushRouteProxyUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Long.valueOf(this.f104522d.getIntent().getLongExtra("KEY_PUSH_DEMOTION_FLAG", 0L));
    }
}
