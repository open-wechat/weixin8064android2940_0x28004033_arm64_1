package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.ui.AppBrandAuthorizeUI;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class o9 extends f {
    public static final int CTRL_INDEX = 192;
    public static final String NAME = "openSetting";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        if (c0Var.I0().i0() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenSetting", "config is null!", null);
            c0Var.a(i16, o("fail:internal error"));
            return;
        }
        Activity activityP0 = c0Var.p0();
        if (activityP0 == null) {
            c0Var.a(i16, o("fail:internal error invalid android context"));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenSetting", "mmActivity is null, invoke fail!", null);
            return;
        }
        String strOptString = c0Var.I0().a0().f28816z == 7 ? jSONObject.optString(gl.d4.COL_USERNAME) : "";
        boolean zOptBoolean = jSONObject.optBoolean("withSubscriptions", false);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strOptString)) {
            strOptString = c0Var.I0().a0().f28810x;
        }
        Intent intentPutExtra = new Intent(c0Var.getF139119d(), (Class<?>) AppBrandAuthorizeUI.class).putExtra("key_username", strOptString);
        intentPutExtra.putExtra("key_app_authorize_jsapi", true);
        intentPutExtra.setClass(activityP0, AppBrandAuthorizeUI.class);
        ue.h.a(activityP0).j(intentPutExtra, new n9(this, zOptBoolean, c0Var, i16));
    }
}
