package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class t implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f76212d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f76213e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f76214f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f76215g;

    public t(com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16, v vVar, String str) {
        this.f76212d = c0Var;
        this.f76213e = i16;
        this.f76214f = vVar;
        this.f76215g = str;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        String strO = this.f76214f.o("ok");
        int i16 = this.f76213e;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f76212d;
        c0Var.a(i16, strO);
        m2.j("MicroMsg.AppBrand.JsApiSaveRuntimeSnapshot", "invokeMM ok, appId=" + c0Var.getAppId() + ", path=" + this.f76215g, null);
    }
}
