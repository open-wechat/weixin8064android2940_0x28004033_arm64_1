package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class w7 extends f {
    public static final int CTRL_INDEX = 102;
    public static final String NAME = "makePhoneCall";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.t8 t8Var = (com.tencent.mm.plugin.appbrand.t8) lVar;
        String strOptString = jSONObject.optString("phoneNumber");
        if (com.tencent.mm.sdk.platformtools.x8.K0(strOptString)) {
            t8Var.a(i16, o("fail"));
            return;
        }
        Activity activityP0 = t8Var.p0();
        if (activityP0 == null) {
            t8Var.a(i16, o("fail"));
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.DIAL");
            intent.setData(Uri.parse("tel:" + Uri.encode(strOptString)));
            ue.h.a(activityP0).j(intent, new v7(this, t8Var, i16));
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiMakePhoneCall", "startActivity failed", null);
            t8Var.a(i16, o("fail"));
        }
    }
}
