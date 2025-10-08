package com.tencent.luggage.sdk.jsapi.component.service;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.jsapi.se;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.br6;
import wq4.kr6;

/* loaded from: classes8.dex */
public class n1 extends z implements com.tencent.mm.plugin.appbrand.debugger.v0 {

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.plugin.appbrand.debugger.a1 f29009r;

    /* renamed from: s, reason: collision with root package name */
    public com.tencent.mm.plugin.appbrand.debugger.g1 f29010s;

    public n1(x xVar) {
        super(xVar);
        G(com.tencent.mm.plugin.appbrand.debugger.v0.class, this);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public com.tencent.mm.plugin.appbrand.jsruntime.t K() {
        com.tencent.mm.plugin.appbrand.debugger.g1 g1Var = new com.tencent.mm.plugin.appbrand.debugger.g1();
        this.f29010s = g1Var;
        return g1Var;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public final boolean V() {
        return false;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public boolean Y() {
        return true;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public boolean a0() {
        return false;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public void e0() {
        ((x) F()).f0();
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public void g0() {
    }

    @Override // da1.r
    public boolean h(String str) {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.debugger.v0
    public void i(String str) {
        kr6 kr6Var = new kr6();
        kr6Var.f403401e = ((com.tencent.mm.plugin.appbrand.service.c0) ((x) F())).l0().getComponentId();
        kr6Var.f403400d = str;
        this.f29010s.Z(kr6Var, "domEvent");
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public void i0() {
        super.i0();
        this.f29010s.f73331m.bringToFront();
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public void o0(AppBrandRuntime appBrandRuntime) {
        super.o0(appBrandRuntime);
        ((x) F()).N();
        com.tencent.mm.plugin.appbrand.debugger.a1 a1Var = new com.tencent.mm.plugin.appbrand.debugger.a1();
        this.f29009r = a1Var;
        a1Var.b((x) F(), ((x) F()).I0().a0().F);
        this.f29009r.f73197x = ((x) F()).I0().a0().H;
        this.f29010s.R(this.f29009r, false, false);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public boolean r0(int i16, String str) {
        if (TextUtils.isEmpty(str)) {
            str = "{}";
        }
        com.tencent.mm.plugin.appbrand.debugger.n1 n1Var = this.f29010s.f73329h;
        n1Var.getClass();
        br6 br6Var = new br6();
        br6Var.f395891e = i16;
        br6Var.f395890d = str;
        n1Var.h(com.tencent.mm.plugin.appbrand.debugger.y1.e(br6Var, n1Var.f73381b, "callInterfaceResult"));
        return true;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.z
    public boolean s0(String str, String str2, int i16, int i17) {
        String str3;
        if (TextUtils.isEmpty(str2)) {
            str2 = "{}";
        }
        str2.length();
        com.tencent.mm.plugin.appbrand.debugger.g1 g1Var = this.f29010s;
        g1Var.f73326e = str;
        String str4 = TextUtils.isEmpty(str2) ? "{}" : str2;
        Object[] objArr = new Object[6];
        objArr[0] = "WeixinJSBridge";
        objArr[1] = "WeixinJSBridge";
        objArr[2] = str;
        objArr[3] = str4;
        if (i16 == 0) {
            str3 = "undefined";
        } else {
            str3 = i16 + "";
        }
        objArr[4] = str3;
        objArr[5] = se.b(null);
        g1Var.evaluateJavascript(String.format("typeof %s !== 'undefined' && %s.subscribeHandler(\"%s\", %s, %s, %s)", objArr), null);
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.debugger.v0
    public String v() throws JSONException {
        JSONObject jSONObjectK0 = ((x) F()).k0();
        return String.format("var __wxConfig = %s;\nvar __wxIndexPage = \"%s\"", jSONObjectK0.toString(), ((x) F()).I0().P().I);
    }
}
