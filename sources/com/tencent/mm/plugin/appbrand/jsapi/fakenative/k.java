package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.qj;

/* loaded from: classes8.dex */
public class k implements i0 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f76193a;

    /* renamed from: b */
    public final /* synthetic */ int f76194b;

    /* renamed from: c */
    public final /* synthetic */ String f76195c;

    /* renamed from: d */
    public final /* synthetic */ JSONObject f76196d;

    /* renamed from: e */
    public final /* synthetic */ int f76197e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.d f76198f;

    /* renamed from: g */
    public final /* synthetic */ JSONObject f76199g;

    /* renamed from: h */
    public final /* synthetic */ h f76200h;

    public k(h hVar, com.tencent.mm.plugin.appbrand.y yVar, int i16, String str, JSONObject jSONObject, int i17, com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.d dVar, JSONObject jSONObject2) {
        this.f76200h = hVar;
        this.f76193a = yVar;
        this.f76194b = i16;
        this.f76195c = str;
        this.f76196d = jSONObject;
        this.f76197e = i17;
        this.f76198f = dVar;
        this.f76199g = jSONObject2;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.fakenative.i0
    public void a(String str, String str2, boolean z16, boolean z17, qj qjVar) {
        final h hVar = this.f76200h;
        hVar.getClass();
        x3.h(new m(hVar));
        if (hVar.f76175g) {
            return;
        }
        boolean zK0 = x8.K0(str);
        final com.tencent.mm.plugin.appbrand.y yVar = this.f76193a;
        final int i16 = this.f76194b;
        if (zK0) {
            m2.e("MicroMsg.JsApiOpenBusinessView", "openBusinessViewByMiniProgram, invalid businessType", null);
            hVar.D(yVar, i16, -4, "fail invalid businessType");
            return;
        }
        if (!z17) {
            y.f76222c.b(yVar, str, this.f76197e, str2, this.f76198f, this.f76199g, null, new j(this, str, str2, z16));
            return;
        }
        String str3 = str2.split(Pattern.quote("?"))[0];
        WxaOpenLiteAppBusinessViewRequest wxaOpenLiteAppBusinessViewRequest = new WxaOpenLiteAppBusinessViewRequest();
        wxaOpenLiteAppBusinessViewRequest.f76122d = qjVar.f408314d;
        wxaOpenLiteAppBusinessViewRequest.f76123e = qjVar.f408315e;
        wxaOpenLiteAppBusinessViewRequest.f76124f = qjVar.f408316f;
        wxaOpenLiteAppBusinessViewRequest.f76125g = qjVar.f408317g;
        wxaOpenLiteAppBusinessViewRequest.f76126h = qjVar.f408318h;
        wxaOpenLiteAppBusinessViewRequest.f76127i = qjVar.f408319i;
        wxaOpenLiteAppBusinessViewRequest.f76128m = qjVar.f408320m;
        wxaOpenLiteAppBusinessViewRequest.f76129n = qjVar.f408321n;
        wxaOpenLiteAppBusinessViewRequest.f76130o = qjVar.f408322o;
        wxaOpenLiteAppBusinessViewRequest.f76131p = qjVar.f408323p;
        wxaOpenLiteAppBusinessViewRequest.f76132q = qjVar.f408324q;
        wxaOpenLiteAppBusinessViewRequest.f76133r = qjVar.f408325r;
        wxaOpenLiteAppBusinessViewRequest.f76134s = this.f76195c;
        wxaOpenLiteAppBusinessViewRequest.f76135t = str;
        wxaOpenLiteAppBusinessViewRequest.f76136u = str3;
        wxaOpenLiteAppBusinessViewRequest.f76137v = yVar.getAppId();
        wxaOpenLiteAppBusinessViewRequest.f76138w = this.f76196d.toString();
        com.tencent.mm.plugin.appbrand.ipc.u uVar = new com.tencent.mm.plugin.appbrand.ipc.u() { // from class: com.tencent.mm.plugin.appbrand.jsapi.fakenative.h$$a
            @Override // com.tencent.mm.plugin.appbrand.ipc.u
            public final void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) throws JSONException {
                String str4;
                String str5;
                WxaOpenLiteAppBusinessViewResult wxaOpenLiteAppBusinessViewResult = (WxaOpenLiteAppBusinessViewResult) appBrandProxyUIProcessTask$ProcessResult;
                h hVar2 = hVar;
                hVar2.getClass();
                com.tencent.mm.plugin.appbrand.y yVar2 = yVar;
                int i17 = i16;
                if (wxaOpenLiteAppBusinessViewResult == null) {
                    m2.e("MicroMsg.JsApiOpenBusinessView", "onReceiveResult get NULL result", null);
                    str4 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
                    str5 = str4 != null ? str4 : "";
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("errno", 4);
                    } catch (Exception e16) {
                        m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                    }
                    yVar2.a(i17, hVar2.u(str5, jSONObject));
                    return;
                }
                m2.j("MicroMsg.JsApiOpenBusinessView", "onReceiveResult result:" + wxaOpenLiteAppBusinessViewResult.f76140e + " data:" + wxaOpenLiteAppBusinessViewResult.f76139d, null);
                f51.d dVar = new f51.d(wxaOpenLiteAppBusinessViewResult.f76139d, wxaOpenLiteAppBusinessViewResult.f76140e);
                if (wxaOpenLiteAppBusinessViewResult.f76141f == null) {
                    yVar2.a(i17, hVar2.q(null, dVar, null));
                    return;
                }
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("data", wxaOpenLiteAppBusinessViewResult.f76141f);
                    yVar2.a(i17, hVar2.q(null, dVar, jSONObject2));
                } catch (JSONException unused) {
                    str4 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
                    str5 = str4 != null ? str4 : "";
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        jSONObject3.put("errno", 4);
                    } catch (Exception e17) {
                        m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
                    }
                    yVar2.a(i17, hVar2.u(str5, jSONObject3));
                }
            }
        };
        Context f139119d = yVar.getF139119d();
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(f139119d, AppBrandProcessProxyUI.class, wxaOpenLiteAppBusinessViewRequest, uVar, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.fakenative.i0
    public void b(int i16, String str, boolean z16, qj qjVar) throws JSONException {
        h hVar = this.f76200h;
        hVar.getClass();
        x3.h(new m(hVar));
        m2.e("MicroMsg.JsApiOpenBusinessView", "openBusinessViewByMiniProgram fail, CGI errCode:%d, errMsg:%s", Integer.valueOf(i16), str);
        int i17 = this.f76194b;
        com.tencent.mm.plugin.appbrand.y yVar = this.f76193a;
        if (!z16) {
            hVar.D(yVar, i17, -2, "fail CGI error");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        String str2 = TextUtils.isEmpty(null) ? "fail:cgi failed for network issues" : null;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        try {
            jSONObject.put("errno", 108);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        yVar.a(i17, hVar.u(str2, jSONObject));
    }
}
