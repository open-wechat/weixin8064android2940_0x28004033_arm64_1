package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes.dex */
public final class p3 implements com.tencent.mm.ipcinvoker.u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f84685a;

    public p3(String str) {
        this.f84685a = str;
    }

    @Override // com.tencent.mm.ipcinvoker.u0
    public final void P() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandDebugUI", "onPostCreate: reconnect:" + this.f84685a, null);
    }
}
