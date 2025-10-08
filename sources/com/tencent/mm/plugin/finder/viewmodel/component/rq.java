package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;

/* loaded from: classes3.dex */
public final class rq implements i40.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ sq f127676a;

    public rq(sq sqVar) {
        this.f127676a = sqVar;
    }

    @Override // i40.s
    public void a(View liteAppView) {
        kotlin.jvm.internal.o.g(liteAppView, "liteAppView");
        com.tencent.mm.sdk.platformtools.m2.j(this.f127676a.f127790d, "startLiteAppView: success,liteAppView:" + liteAppView, null);
    }

    @Override // i40.s
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.e(this.f127676a.f127790d, "startLiteAppView: fail!", null);
    }
}
