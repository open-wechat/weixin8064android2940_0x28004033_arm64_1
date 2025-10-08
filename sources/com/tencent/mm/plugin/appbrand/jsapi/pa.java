package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class pa extends f {
    public static final int CTRL_INDEX = 1050;
    public static final String NAME = "phoneBindCardEntry";

    /* renamed from: g, reason: collision with root package name */
    public final int f77620g = je.a.a(this);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        c0 c0Var = (c0) lVar;
        Activity activityU = c0Var.getRuntime().U();
        if (activityU == null) {
            c0Var.a(i16, o("fail:internal error invalid android context"));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiPhoneBindCardEntry", "mmActivity is null, invoke fail!", null);
            return;
        }
        ue.h.a(activityU).f(new oa(this, c0Var, i16));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPhoneBindCardEntry", "get data: %s", jSONObject.toString());
        Bundle bundle = new Bundle();
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_APPID, c0Var.getAppId());
        bundle.putString("nonce_str", jSONObject.optString("noncestr"));
        bundle.putString("timeStamp", jSONObject.optString(AppMeasurement.Param.TIMESTAMP));
        bundle.putString("package", jSONObject.optString("package"));
        bundle.putString("paySign", jSONObject.optString("paysign"));
        bundle.putString("signType", jSONObject.optString("signtype"));
        bundle.putString("jsapiName", NAME);
        bundle.putInt("jsapi_type", 1);
        oq4.l.n(activityU, "wallet", ".ui.WXPayJsApiKindaEntranceUI", new Intent().putExtras(bundle), this.f77620g);
    }
}
