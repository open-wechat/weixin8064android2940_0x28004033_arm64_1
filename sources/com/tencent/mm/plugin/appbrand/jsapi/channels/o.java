package com.tencent.mm.plugin.appbrand.jsapi.channels;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class o extends m {

    /* renamed from: g */
    public final boolean f75733g = true;

    public o() {
        ib1.e.a(k());
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.channels.m
    public void C(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, JSONObject jSONObject2, int i16) throws JSONException {
        String strOptString;
        if (lVar == null) {
            return;
        }
        Context f139119d = lVar.getF139119d();
        if (f139119d == null) {
            m2.s("MicroMsg.AppBrand.JsApiOpenChannelsCommon", "invoke, context is null", null);
            lVar.a(i16, o("fail:internal error invalid android context"));
            return;
        }
        m2.j("MicroMsg.AppBrand.JsApiOpenChannelsCommon", "invoke, data: " + jSONObject, null);
        JSONObject jSONObject3 = jSONObject == null ? new JSONObject() : jSONObject;
        try {
            jSONObject3.put("action", E());
            String appId = lVar.getAppId();
            if (jSONObject2 == null || (strOptString = jSONObject2.optString("appId", appId)) == null) {
                strOptString = appId;
            }
            m2.j("MicroMsg.AppBrand.JsApiOpenChannelsCommon", "invoke, privateData: " + jSONObject2 + ", envAppId: " + appId + ", appId: " + strOptString, null);
            jSONObject3.put("sourceId", strOptString);
            if (F()) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("appid", lVar.getAppId());
                if (jSONObject3.has("reportExtraInfo")) {
                    jSONObject4.put("passthrough", jSONObject3.opt("reportExtraInfo"));
                }
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("weapp_info", jSONObject4);
                m2.j("MicroMsg.AppBrand.JsApiOpenChannelsCommon", "invoke, reportExtInfo: " + jSONObject5, null);
                jSONObject3.put("reportExtraInfo", jSONObject5);
            }
            if (!J(jSONObject3, jSONObject)) {
                m2.s("MicroMsg.AppBrand.JsApiOpenChannelsCommon", "invoke, preProcessExtInfo fail", null);
                lVar.a(i16, o("fail:internal error"));
                return;
            }
            JSONObject jSONObject6 = new JSONObject();
            try {
                jSONObject6.put("extInfo", jSONObject3);
                D(lVar, i16, f139119d, jSONObject6);
            } catch (Exception e16) {
                m2.s("MicroMsg.AppBrand.JsApiOpenChannelsCommon", "invoke, put extInfo fail since " + e16, null);
                lVar.a(i16, o("fail:internal error"));
            }
        } catch (Exception e17) {
            m2.s("MicroMsg.AppBrand.JsApiOpenChannelsCommon", "invoke, put fail since " + e17, null);
            lVar.a(i16, o("fail:internal error"));
        }
    }

    public void D(com.tencent.mm.plugin.appbrand.jsapi.l env, int i16, Context context, JSONObject extInfoWrapperJsonObj) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(extInfoWrapperJsonObj, "extInfoWrapperJsonObj");
        String string = extInfoWrapperJsonObj.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        EnterFinderRequest enterFinderRequest = new EnterFinderRequest(string, G());
        n nVar = new n(env, i16, this);
        Intent intentK = K(context);
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(context, AppBrandProcessProxyUI.class, enterFinderRequest, nVar, intentK);
    }

    public abstract String E();

    public boolean F() {
        return this.f75733g;
    }

    public boolean G() {
        return false;
    }

    public String H(String originErrMsg, int i16) {
        kotlin.jvm.internal.o.g(originErrMsg, "originErrMsg");
        return originErrMsg;
    }

    public JSONObject I(JSONObject jSONObject) {
        return jSONObject;
    }

    public boolean J(JSONObject extInfoJsonObj, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(extInfoJsonObj, "extInfoJsonObj");
        return true;
    }

    public Intent K(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return null;
    }
}
