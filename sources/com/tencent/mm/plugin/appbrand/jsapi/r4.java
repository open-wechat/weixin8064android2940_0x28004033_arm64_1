package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.Intent;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class r4 extends f {
    public static final int CTRL_INDEX = 501;
    public static final String NAME = "chooseInvoice";

    /* renamed from: g, reason: collision with root package name */
    public final int f77978g = je.a.a(this);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.t8 t8Var = (com.tencent.mm.plugin.appbrand.t8) lVar;
        if (jSONObject == null) {
            t8Var.a(i16, o("fail"));
            return;
        }
        Activity activityP0 = t8Var.p0();
        if (activityP0 == null) {
            t8Var.a(i16, o("fail"));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseInvoice", "mmActivity is null, invoke fail!", null);
            return;
        }
        int iOptInt = jSONObject.optInt("timeStamp");
        String strOptString = jSONObject.optString("nonceStr");
        String strOptString2 = jSONObject.optString("signType");
        String strOptString3 = jSONObject.optString("cardSign");
        Intent intent = new Intent();
        intent.putExtra(ConstantsKinda.INTENT_LITEAPP_APPID, t8Var.getAppId());
        intent.putExtra("sign_type", strOptString2);
        intent.putExtra("card_sign", strOptString3);
        intent.putExtra("time_stamp", iOptInt);
        intent.putExtra("nonce_str", strOptString);
        intent.putExtra("can_multi_select", 1);
        intent.putExtra("card_type", "INVOICE");
        intent.putExtra("key_from_scene", 7);
        ue.h.a(activityP0).f(new q4(this, t8Var, i16));
        oq4.l.o(activityP0, "card", ".ui.CardListSelectedUI", intent, this.f77978g, false);
    }
}
