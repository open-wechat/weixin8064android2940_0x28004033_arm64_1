package com.tencent.mm.plugin.appbrand.jsapi.channels;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class u extends r {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "private_openChannelsLive";

    /* renamed from: h, reason: collision with root package name */
    public final boolean f75739h = true;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.channels.o, com.tencent.mm.plugin.appbrand.jsapi.channels.m
    public void C(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, JSONObject jSONObject2, int i16) throws JSONException {
        super.C(lVar, jSONObject, jSONObject2, i16);
        ((tk0.a0) ((tk0.r) bv4.n0.c(tk0.r.class))).aa(tk0.t.f365129f);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.channels.o
    public boolean F() {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.channels.o
    public boolean G() {
        return this.f75739h;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.channels.o
    public JSONObject I(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return jSONObject;
        }
        try {
            jSONObject.put("feedbackInfo", new JSONArray(jSONObject.getString("feedbackInfo")));
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrand.JsApiOpenChannelsLivePrivate", "process feedbackInfo failure since " + e16, null);
        }
        return jSONObject;
    }
}
