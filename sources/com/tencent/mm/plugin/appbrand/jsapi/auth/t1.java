package com.tencent.mm.plugin.appbrand.jsapi.auth;

import java.util.HashMap;

/* loaded from: classes6.dex */
public final class t1 implements v4 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f75269a;

    /* renamed from: b */
    public final /* synthetic */ int f75270b;

    /* renamed from: c */
    public final /* synthetic */ v1 f75271c;

    public t1(com.tencent.mm.plugin.appbrand.y yVar, int i16, v1 v1Var) {
        this.f75269a = yVar;
        this.f75270b = i16;
        this.f75271c = v1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.v4
    public void a() {
        StringBuilder sb6 = new StringBuilder("onUserCancel appId:");
        com.tencent.mm.plugin.appbrand.y yVar = this.f75269a;
        sb6.append(yVar.getAppId());
        sb6.append(", callbackId:");
        int i16 = this.f75270b;
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiChooseLicensePlate", sb6.toString(), null);
        yVar.a(i16, this.f75271c.o("fail cancel"));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.v4
    public void b(String plateNo) {
        kotlin.jvm.internal.o.g(plateNo, "plateNo");
        StringBuilder sb6 = new StringBuilder("onPlateNoChosen plateNo:");
        sb6.append(plateNo);
        sb6.append(", appId:");
        com.tencent.mm.plugin.appbrand.y yVar = this.f75269a;
        sb6.append(yVar.getAppId());
        sb6.append(", callbackId:");
        int i16 = this.f75270b;
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiChooseLicensePlate", sb6.toString(), null);
        HashMap map = new HashMap();
        map.put("plateNumber", plateNo);
        yVar.a(i16, this.f75271c.r("ok", map));
    }
}
