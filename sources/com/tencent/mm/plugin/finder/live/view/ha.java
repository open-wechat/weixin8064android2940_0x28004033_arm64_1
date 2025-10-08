package com.tencent.mm.plugin.finder.live.view;

import android.view.View;

/* loaded from: classes3.dex */
public final class ha implements i40.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ us4.n f109995a;

    public ha(us4.n nVar) {
        this.f109995a = nVar;
    }

    @Override // i40.s
    public void a(View liteAppView) {
        kotlin.jvm.internal.o.g(liteAppView, "liteAppView");
        com.tencent.mm.sdk.platformtools.m2.s("FinderLiveProductSizeAssistPanelView", "startLiteAppView: success,liteAppView:" + liteAppView, null);
        this.f109995a.a(Boolean.TRUE);
    }

    @Override // i40.s
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.e("FinderLiveProductSizeAssistPanelView", "startLiteAppView: fail!", null);
        this.f109995a.a(Boolean.FALSE);
    }
}
