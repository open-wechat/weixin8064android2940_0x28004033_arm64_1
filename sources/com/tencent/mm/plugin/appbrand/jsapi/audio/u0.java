package com.tencent.mm.plugin.appbrand.jsapi.audio;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class u0 extends com.tencent.mm.plugin.appbrand.v0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nt0.i2 f74823d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f74824e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e1 f74825f;

    public u0(e1 e1Var, nt0.i2 i2Var, com.tencent.mm.plugin.appbrand.service.c0 c0Var) {
        this.f74825f = e1Var;
        this.f74823d = i2Var;
        this.f74824e = c0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() throws JSONException {
        nt0.i2 i2Var = this.f74823d;
        String strF = i2Var.f("appId", "");
        i2Var.e("pkgType", 0);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("operationType", "stop");
        } catch (JSONException unused) {
        }
        e1 e1Var = this.f74825f;
        JsApiOperateMusicPlayer$OperateMusicPlayer jsApiOperateMusicPlayer$OperateMusicPlayer = new JsApiOperateMusicPlayer$OperateMusicPlayer(e1Var, this.f74824e, e1Var.f74720g.f74581m);
        jsApiOperateMusicPlayer$OperateMusicPlayer.f74582n = jSONObject.toString();
        jsApiOperateMusicPlayer$OperateMusicPlayer.f74583o = strF;
        jsApiOperateMusicPlayer$OperateMusicPlayer.f74586r = -1;
        jsApiOperateMusicPlayer$OperateMusicPlayer.f74577f = i2Var;
        jsApiOperateMusicPlayer$OperateMusicPlayer.e();
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void e(com.tencent.mm.plugin.appbrand.w0 w0Var) throws JSONException {
        nt0.i2 i2Var = this.f74823d;
        String strF = i2Var.f("appId", "");
        i2Var.e("pkgType", 0);
        int iOrdinal = w0Var.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f74824e;
            if (c0Var.I0().H1().f82713f == 1023) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("operationType", "pause");
            } catch (JSONException unused) {
            }
            e1 e1Var = this.f74825f;
            JsApiOperateMusicPlayer$OperateMusicPlayer jsApiOperateMusicPlayer$OperateMusicPlayer = new JsApiOperateMusicPlayer$OperateMusicPlayer(e1Var, c0Var, e1Var.f74720g.f74581m);
            jsApiOperateMusicPlayer$OperateMusicPlayer.f74582n = jSONObject.toString();
            jsApiOperateMusicPlayer$OperateMusicPlayer.f74583o = strF;
            jsApiOperateMusicPlayer$OperateMusicPlayer.f74577f = i2Var;
            jsApiOperateMusicPlayer$OperateMusicPlayer.d();
        }
    }
}
