package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes7.dex */
public class o6 implements vt0.l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v6 f84670a;

    public o6(AppBrandProcessShareMessageProxyUI appBrandProcessShareMessageProxyUI, v6 v6Var) {
        this.f84670a = v6Var;
    }

    @Override // vt0.l0
    public void a(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandProcessShareMessageProxyUI", "onLoadImageResult, result:%d", Integer.valueOf(i16));
        v6 v6Var = this.f84670a;
        v6Var.f85049d = true;
        if (v6Var.f85048c) {
            com.tencent.mm.sdk.platformtools.x3.l(v6Var.f85054i);
            v6Var.a();
        }
    }
}
