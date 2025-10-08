package com.tencent.mm.plugin.appbrand.jsapi.channels;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class d0 extends o {
    private static final int CTRL_INDEX = 969;
    private static final String NAME = "openChannelsUserProfile";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.channels.o, com.tencent.mm.plugin.appbrand.jsapi.channels.m
    public void C(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, JSONObject jSONObject2, int i16) throws JSONException {
        super.C(lVar, jSONObject, jSONObject2, i16);
        ((tk0.a0) ((tk0.r) bv4.n0.c(tk0.r.class))).aa(tk0.t.f365134n);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.channels.o
    public String E() {
        return com.tencent.mm.plugin.appbrand.jsapi.finder.g0.NAME;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.channels.o
    public boolean J(JSONObject extInfoJsonObj, JSONObject jSONObject) throws JSONException {
        kotlin.jvm.internal.o.g(extInfoJsonObj, "extInfoJsonObj");
        try {
            extInfoJsonObj.put("commentScene", 15);
            return true;
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrand.JsApiOpenChannelsUserProfile", "preProcessExtInfo, fail since " + e16, null);
            return false;
        }
    }
}
