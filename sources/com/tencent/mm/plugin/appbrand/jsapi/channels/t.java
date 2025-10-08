package com.tencent.mm.plugin.appbrand.jsapi.channels;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class t extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 1044;
    private static final String NAME = "openChannelsLiveCollection";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        if (lVar == null) {
            m2.s("MicroMsg.AppBrand.JsApiOpenChannelsLiveCollection", "invoke, env is null", null);
            return;
        }
        Context context = lVar.getContext();
        if (context == null) {
            m2.s("MicroMsg.AppBrand.JsApiOpenChannelsLiveCollection", "invoke, context is null", null);
            lVar.a(i16, o("fail:internal error invalid android context"));
            return;
        }
        if (jSONObject == null) {
            m2.s("MicroMsg.AppBrand.JsApiOpenChannelsLiveCollection", "invoke, data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("action", "openFinderMultiMoreLive");
            jSONObject2.put("extInfo", jSONObject);
            String string = jSONObject2.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            OpenChannelsLiveCollectionRequest openChannelsLiveCollectionRequest = new OpenChannelsLiveCollectionRequest(string);
            s sVar = new s(lVar, i16, this);
            Intent intentA = com.tencent.mm.plugin.appbrand.ipc.e.a(context);
            Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
            AppBrandProcessProxyUI.N6(context, AppBrandProcessProxyUI.class, openChannelsLiveCollectionRequest, sVar, intentA);
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrand.JsApiOpenChannelsLiveCollection", "invoke, put fail since " + e16, null);
            lVar.a(i16, o("fail:internal error"));
        }
    }
}
