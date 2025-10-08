package com.tencent.mm.plugin.appbrand.extendplugin;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsruntime.t;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class g extends com.tencent.mm.plugin.appbrand.jsapi.f {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        p5 p5VarL0;
        String str;
        if (lVar == null) {
            m2.s("MicroMsg.SameLayer.AppBrandPluginAsyncJsApi", "component is null", null);
            return;
        }
        int iD = D(jSONObject);
        if (iD == -1) {
            m2.s("MicroMsg.SameLayer.AppBrandPluginAsyncJsApi", "no viewId in data", null);
            str = TextUtils.isEmpty("fail:no viewId in data") ? "fail:internal error" : "fail:no viewId in data";
            String str2 = z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i16, u(str, jSONObject2));
            return;
        }
        t f139120e = lVar instanceof p5 ? lVar.getF139120e() : (!(lVar instanceof t8) || (p5VarL0 = ((t8) lVar).l0()) == null) ? null : p5VarL0.getF139120e();
        if (E(lVar, jSONObject, i16)) {
            return;
        }
        ze.g gVar = f139120e == null ? null : (ze.g) f139120e.r0(ze.g.class);
        if (gVar == null) {
            m2.s("MicroMsg.SameLayer.AppBrandPluginAsyncJsApi", "invalid js runtime", null);
            str = TextUtils.isEmpty("fail:invalid runtime") ? "fail:internal error" : "fail:invalid runtime";
            String str3 = z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 4);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            lVar.a(i16, u(str, jSONObject3));
            return;
        }
        nf.c webViewPluginClientProxy = gVar.getWebViewPluginClientProxy();
        if (webViewPluginClientProxy != null) {
            ((nf.a) webViewPluginClientProxy).e(C(), iD, new b(i16, jSONObject, lVar, this));
            return;
        }
        m2.s("MicroMsg.SameLayer.AppBrandPluginAsyncJsApi", "webview has no plugin client", null);
        str = TextUtils.isEmpty("fail:webview has no plugin client") ? "fail:internal error" : "fail:webview has no plugin client";
        String str4 = z.f182616a;
        JSONObject jSONObject4 = new JSONObject();
        try {
            jSONObject4.put("errno", 4);
        } catch (Exception e18) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
        }
        lVar.a(i16, u(str, jSONObject4));
    }

    public abstract String C();

    public int D(JSONObject jSONObject) {
        if (jSONObject == null) {
            return -1;
        }
        return jSONObject.optInt("viewId", -1);
    }

    public boolean E(l lVar, JSONObject jSONObject, int i16) {
        return false;
    }
}
