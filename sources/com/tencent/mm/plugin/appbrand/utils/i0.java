package com.tencent.mm.plugin.appbrand.utils;

/* loaded from: classes8.dex */
public final class i0 implements yt4.m0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f85224a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f85225b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f85226c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ib1.m0 f85227d;

    public i0(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, int i16, ib1.m0 m0Var) {
        this.f85224a = lVar;
        this.f85225b = str;
        this.f85226c = i16;
        this.f85227d = m0Var;
    }

    @Override // yt4.m0
    public final void a(yt4.i0 i0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPermissionDelegateLogic", "requestPermission appid:" + this.f85224a.getAppId() + " permission:" + this.f85225b + " business:" + this.f85226c + " grantResult:" + i0Var, null);
        int i16 = (i0Var == null ? -1 : h0.f85210a[i0Var.ordinal()]) == 1 ? 0 : -1;
        ib1.m0 m0Var = this.f85227d;
        if (m0Var != null) {
            m0Var.a(i16);
        }
    }
}
