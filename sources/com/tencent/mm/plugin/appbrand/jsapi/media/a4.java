package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.app.Activity;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class a4 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 532;
    public static final String NAME = "chooseMessageFile";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var = (com.tencent.mm.plugin.appbrand.jsapi.c0) lVar;
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMessageFile", "data is null", null);
            c0Var.a(i16, o("fail:invalid data"));
            return;
        }
        Activity activityU = c0Var.getRuntime().U();
        if (activityU == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMessageFile", "context is null, invoke with appId:%s, callbackId:%d", c0Var.getAppId(), Integer.valueOf(i16));
            c0Var.a(i16, o("fail:internal error invalid android context"));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMessageFile", "chooseMsgFile data:%s, appId:%s, callbackId:%d", jSONObject, c0Var.getAppId(), Integer.valueOf(i16));
        String strOptString = jSONObject.optString("type", FlattProperty.PROC_ALL);
        String strOptString2 = jSONObject.optString("extension", "");
        int iOptInt = jSONObject.optInt("count", 9);
        ((do1.d) ((ln.k) bv4.n0.c(ln.k.class))).da(activityU, strOptString, iOptInt, strOptString2, new z3(this, c0Var, i16));
    }
}
