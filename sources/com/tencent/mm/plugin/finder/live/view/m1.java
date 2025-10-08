package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class m1 implements i40.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f110111a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Continuation f110112b;

    public m1(kotlin.jvm.internal.c0 c0Var, Continuation continuation) {
        this.f110111a = c0Var;
        this.f110112b = continuation;
    }

    @Override // i40.s
    public void a(View liteAppView) {
        kotlin.jvm.internal.o.g(liteAppView, "liteAppView");
        com.tencent.mm.sdk.platformtools.m2.s("FinderLiveAnchorDataPanelView", "startLiteAppView: success,liteAppView:" + liteAppView, null);
        FinderLiveAnchorDataPanelView.d(this.f110111a, this.f110112b, true);
    }

    @Override // i40.s
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.e("FinderLiveAnchorDataPanelView", "startLiteAppView: fail!", null);
        FinderLiveAnchorDataPanelView.d(this.f110111a, this.f110112b, false);
    }
}
