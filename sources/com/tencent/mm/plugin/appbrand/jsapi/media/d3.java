package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class d3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f76919d;

    /* renamed from: e */
    public final /* synthetic */ JSONObject f76920e;

    /* renamed from: f */
    public final /* synthetic */ int f76921f;

    /* renamed from: g */
    public final /* synthetic */ JsApiChooseMedia$ChooseRequest f76922g;

    /* renamed from: h */
    public final /* synthetic */ x3 f76923h;

    public d3(x3 x3Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16, JsApiChooseMedia$ChooseRequest jsApiChooseMedia$ChooseRequest) {
        this.f76923h = x3Var;
        this.f76919d = lVar;
        this.f76920e = jSONObject;
        this.f76921f = i16;
        this.f76922g = jsApiChooseMedia$ChooseRequest;
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONObject jSONObject = this.f76920e;
        int i16 = this.f76921f;
        JsApiChooseMedia$ChooseRequest jsApiChooseMedia$ChooseRequest = this.f76922g;
        x3 x3Var = this.f76923h;
        x3Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "showSelectMenu", null);
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f76919d;
        Context f139119d = lVar.getF139119d();
        com.tencent.mm.ui.tools.m5 m5Var = new com.tencent.mm.ui.tools.m5(f139119d);
        e3 e3Var = new e3(x3Var, lVar, i16);
        m5Var.f197257h = e3Var;
        m5Var.f197254e.f198453d = e3Var;
        m5Var.a(null, new f3(x3Var, f139119d), new g3(x3Var, jsApiChooseMedia$ChooseRequest, lVar, jSONObject, i16), new h3(x3Var, lVar, i16));
    }
}
