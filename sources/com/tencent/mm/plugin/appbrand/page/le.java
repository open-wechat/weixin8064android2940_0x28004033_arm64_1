package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes6.dex */
public final class le implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.menu.t0 f81751d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f81752e;

    public le(com.tencent.mm.plugin.appbrand.menu.t0 t0Var, String str) {
        this.f81751d = t0Var;
        this.f81752e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.appbrand.menu.t0 t0Var = this.f81751d;
        if (t0Var != null) {
            t0Var.f81032d.k("share_to_user", this.f81752e);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.WxaMenuHelper", "safeSetString, menuInfo is null, key: share_to_user", null);
        }
    }
}
