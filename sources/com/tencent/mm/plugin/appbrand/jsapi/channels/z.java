package com.tencent.mm.plugin.appbrand.jsapi.channels;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class z extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 1001;
    private static final String NAME = "openChannelsRewardedVideoAd";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        ((tk0.a0) ((tk0.r) bv4.n0.c(tk0.r.class))).aa(tk0.t.f365128e);
        if (lVar == null) {
            m2.s("MicroMsg.AppBrand.JsApiOpenChannelsRewardedVideoAd", "invoke, env is null", null);
            return;
        }
        if (lVar.getF139119d() == null) {
            m2.s("MicroMsg.AppBrand.JsApiOpenChannelsRewardedVideoAd", "invoke, context is null", null);
            lVar.a(i16, o("fail:internal error invalid android context"));
            return;
        }
        if (jSONObject == null) {
            m2.s("MicroMsg.AppBrand.JsApiOpenChannelsRewardedVideoAd", "invoke, data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("action", NAME);
            jSONObject2.put("extInfo", jSONObject);
            String string = jSONObject2.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            Context f139119d = lVar.getF139119d();
            OpenChannelsRewardedVideoAdRequest openChannelsRewardedVideoAdRequest = new OpenChannelsRewardedVideoAdRequest(string);
            y yVar = new y(lVar, i16, this);
            Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
            AppBrandProcessProxyUI.N6(f139119d, AppBrandProcessProxyUI.class, openChannelsRewardedVideoAdRequest, yVar, null);
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrand.JsApiOpenChannelsRewardedVideoAd", "invoke, put fail since " + e16, null);
            lVar.a(i16, o("fail:internal error"));
        }
    }
}
