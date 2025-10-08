package com.tencent.mm.plugin.appbrand.jsapi.audio;

import com.tencent.mm.plugin.appbrand.t8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class f1 extends com.tencent.mm.plugin.appbrand.v0 {

    /* renamed from: d */
    public final /* synthetic */ String f74726d;

    /* renamed from: e */
    public final /* synthetic */ t8 f74727e;

    /* renamed from: f */
    public final /* synthetic */ int f74728f;

    /* renamed from: g */
    public final /* synthetic */ k1 f74729g;

    public f1(k1 k1Var, String str, t8 t8Var, int i16) {
        this.f74729g = k1Var;
        this.f74726d = str;
        this.f74727e = t8Var;
        this.f74728f = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() throws JSONException {
        String str = this.f74726d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Record.JsApiOperateRecorder", "onDestroy, appId:%s", str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("operationType", "stop");
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Record.JsApiOperateRecorder", e16, "", new Object[0]);
        }
        k1 k1Var = this.f74729g;
        if (k1Var.f74778g == null) {
            k1Var.f74778g = new j1(k1Var, this.f74727e, this.f74728f);
        }
        k1Var.f74778g.f74763n = jSONObject.toString();
        j1 j1Var = k1Var.f74778g;
        j1Var.f74762m = str;
        j1Var.f74767r = -1;
        System.currentTimeMillis();
        j1Var.a();
        com.tencent.mm.plugin.appbrand.x0.e(str, this);
        k1.f74777n.remove(str);
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void e(com.tencent.mm.plugin.appbrand.w0 w0Var) throws JSONException {
        String str = this.f74726d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Record.JsApiOperateRecorder", "onPause, appId:%s", str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("operationType", "pause");
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Record.JsApiOperateRecorder", e16, "", new Object[0]);
        }
        k1 k1Var = this.f74729g;
        if (k1Var.f74778g == null) {
            k1Var.f74778g = new j1(k1Var, this.f74727e, this.f74728f);
        }
        k1Var.f74778g.f74763n = jSONObject.toString();
        j1 j1Var = k1Var.f74778g;
        j1Var.f74762m = str;
        j1Var.f74767r = -1;
        j1Var.c();
    }
}
