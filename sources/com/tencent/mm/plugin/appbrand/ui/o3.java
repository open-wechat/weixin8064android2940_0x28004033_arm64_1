package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes.dex */
public final class o3 implements com.tencent.mm.ipcinvoker.t0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f84667d;

    public o3(String str) {
        this.f84667d = str;
    }

    @Override // com.tencent.mm.ipcinvoker.t0
    public final void h() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandDebugUI", "onPostCreate: disconnect:" + this.f84667d, null);
    }
}
