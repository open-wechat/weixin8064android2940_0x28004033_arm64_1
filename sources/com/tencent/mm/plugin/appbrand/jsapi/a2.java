package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.Intent;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class a2 extends f {
    public static final int CTRL_INDEX = 58;
    public static final String NAME = "addCard";

    /* renamed from: g, reason: collision with root package name */
    public final int f74260g = je.a.a(this);

    /* renamed from: h, reason: collision with root package name */
    public int f74261h;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        c0 c0Var = (c0) lVar;
        Activity activityU = c0Var.getRuntime().U();
        if (activityU == null) {
            c0Var.a(i16, o("fail:internal error invalid android context"));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiAddCard", "mmActivity is null, invoke fail! with appId[%s] callbackId[%d]", c0Var.getAppId(), Integer.valueOf(i16));
            return;
        }
        Intent intent = new Intent();
        String strOptString = jSONObject.optString("cardList");
        if (com.tencent.mm.sdk.platformtools.x8.K0(strOptString)) {
            c0Var.a(i16, o("fail:invalid data"));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiAddCard", "cardList is null, invoke fail!", null);
            return;
        }
        this.f74261h = i16;
        ue.h.a(activityU).f(new z1(this, c0Var));
        intent.putExtra("key_in_card_list", strOptString);
        intent.putExtra("key_from_scene", 26);
        h21.o0 o0VarI0 = c0Var.getRuntime().i0();
        if (o0VarI0 != null && o0VarI0.f258277r != null) {
            intent.putExtra("key_from_appbrand_type", o0VarI0.f258277r.f71036d);
        }
        oq4.l.n(activityU, "card", ".ui.CardAddEntranceUI", intent, this.f74260g);
    }
}
