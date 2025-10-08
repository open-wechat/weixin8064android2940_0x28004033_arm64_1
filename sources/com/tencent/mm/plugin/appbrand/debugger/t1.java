package com.tencent.mm.plugin.appbrand.debugger;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.br6;
import wq4.kr6;

@Deprecated
/* loaded from: classes8.dex */
public final class t1 extends com.tencent.mm.plugin.appbrand.service.c0 implements v0 {
    public a1 Y;
    public g1 Z;

    @Override // com.tencent.mm.plugin.appbrand.service.c0, com.tencent.luggage.sdk.jsapi.component.service.x, com.tencent.mm.plugin.appbrand.t8
    public void B0(AppBrandRuntime appBrandRuntime) {
        super.B0(appBrandRuntime);
        N();
        a1 a1Var = new a1();
        this.Y = a1Var;
        a1Var.b(this, I0().a0().F);
        this.Z.R(this.Y, false, false);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.x, com.tencent.mm.plugin.appbrand.t8, com.tencent.mm.plugin.appbrand.jsapi.m
    public com.tencent.mm.plugin.appbrand.jsruntime.t K() {
        g1 g1Var = new g1();
        this.Z = g1Var;
        return g1Var;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.x, com.tencent.mm.plugin.appbrand.jsapi.m, com.tencent.mm.plugin.appbrand.jsapi.l
    public void a(int i16, String str) {
        if (x8.K0(str)) {
            str = "{}";
        }
        n1 n1Var = this.Z.f73329h;
        n1Var.getClass();
        br6 br6Var = new br6();
        br6Var.f395891e = i16;
        br6Var.f395890d = str;
        n1Var.h(y1.e(br6Var, n1Var.f73381b, "callInterfaceResult"));
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.x, da1.r
    public boolean h(String str) {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.debugger.v0
    public void i(String str) {
        kr6 kr6Var = new kr6();
        kr6Var.f403401e = I0().d0().getCurrentPage().getCurrentPageView().getComponentId();
        kr6Var.f403400d = str;
        this.Z.Z(kr6Var, "domEvent");
    }

    @Override // com.tencent.mm.plugin.appbrand.debugger.v0
    public String v() throws JSONException {
        JSONObject jSONObjectK0 = k0();
        return String.format("var __wxConfig = %s;\nvar __wxIndexPage = \"%s\"", jSONObjectK0.toString(), I0().P().I);
    }

    @Override // com.tencent.mm.plugin.appbrand.service.c0, com.tencent.mm.plugin.appbrand.t8
    public void z0() {
        f0();
    }
}
