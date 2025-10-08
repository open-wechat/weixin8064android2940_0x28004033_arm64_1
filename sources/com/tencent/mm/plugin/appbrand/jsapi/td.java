package com.tencent.mm.plugin.appbrand.jsapi;

import android.graphics.Rect;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class td extends f {
    public static final int CTRL_INDEX = 626;
    public static final String NAME = "showImageOperateSheet";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        com.tencent.mm.plugin.appbrand.page.h7 h7Var = (com.tencent.mm.plugin.appbrand.page.h7) lVar;
        try {
            String string = jSONObject.getString("imageUrl");
            String string2 = jSONObject.getString("imageBase64");
            int iC = zc1.z.c(jSONObject.getInt("elementLeft"));
            int iC2 = zc1.z.c(jSONObject.getInt("elementTop"));
            new wc(h7Var, string, string2, new Rect(iC, iC2, zc1.z.c(jSONObject.getInt("elementWidth")) + iC, zc1.z.c(jSONObject.getInt("elementHeight")) + iC2)).d();
            h7Var.a(i16, o("ok"));
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShowImageOperateSheet", "fail exp:%s", e16.getLocalizedMessage());
            h7Var.a(i16, o("fail invalid params"));
        }
    }
}
