package com.tencent.mm.plugin.appbrand.jsapi.channels;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class g0 extends m {
    private static final int CTRL_INDEX = 1042;
    private static final String NAME = "reserveChannelsLive";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.channels.m
    public void C(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, JSONObject jSONObject2, int i16) throws JSONException {
        String strOptString;
        if (lVar == null) {
            return;
        }
        Context context = lVar.getContext();
        if (context == null) {
            m2.s("MicroMsg.AppBrand.JsApiReserveChannelsLive", "invoke, context is null", null);
            lVar.a(i16, o("fail:internal error invalid android context"));
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            String appId = lVar.getAppId();
            if (jSONObject2 == null || (strOptString = jSONObject2.optString("appId", appId)) == null) {
                strOptString = appId;
            }
            m2.j("MicroMsg.AppBrand.JsApiReserveChannelsLive", "invoke, privateData: " + jSONObject2 + ", envAppId: " + appId + ", appId: " + strOptString, null);
            jSONObject.put("appId", strOptString);
        } catch (Exception unused) {
        }
        m2.j("MicroMsg.AppBrand.JsApiReserveChannelsLive", "invoke, paramsJsonObj: " + jSONObject, null);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        ReserveChannelsLiveRequest reserveChannelsLiveRequest = new ReserveChannelsLiveRequest(string);
        f0 f0Var = new f0(lVar, i16, this);
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(context, AppBrandProcessProxyUI.class, reserveChannelsLiveRequest, f0Var, null);
    }
}
