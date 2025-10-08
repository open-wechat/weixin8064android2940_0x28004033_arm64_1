package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.Intent;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class a9 extends f {
    public static final int CTRL_INDEX = 59;
    public static final String NAME = "openCard";

    /* renamed from: g, reason: collision with root package name */
    public final int f74287g = je.a.a(this);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.t8 t8Var = (com.tencent.mm.plugin.appbrand.t8) lVar;
        Intent intent = new Intent();
        Activity activityU = t8Var.getRuntime().U();
        if (activityU == null) {
            t8Var.a(i16, o("fail:internal error invalid android context"));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenCard", "mmActivity is null, invoke fail! with appId[%s] callbackId[%d]", t8Var.getAppId(), Integer.valueOf(i16));
            return;
        }
        String strOptString = jSONObject.optString("cardList");
        if (com.tencent.mm.sdk.platformtools.x8.K0(strOptString)) {
            t8Var.a(i16, o("fail"));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenCard", "cardList is null, invoke fail!", null);
            return;
        }
        ue.h.a(activityU).f(new z8(this, t8Var, i16));
        intent.putExtra("key_app_id", t8Var.getAppId());
        intent.putExtra("card_list", strOptString);
        intent.putExtra("key_from_scene", 26);
        h21.o0 o0Var = (h21.o0) t8Var.b(h21.o0.class);
        if (o0Var != null && o0Var.f258277r != null) {
            intent.putExtra("key_from_appbrand_type", o0Var.f258277r.f71036d);
        }
        oq4.l.n(activityU, "card", ".ui.CardViewEntranceUI", intent, this.f74287g);
    }
}
