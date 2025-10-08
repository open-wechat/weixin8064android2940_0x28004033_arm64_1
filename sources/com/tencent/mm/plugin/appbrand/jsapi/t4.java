package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.Intent;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class t4 extends f {
    public static final int CTRL_INDEX = 286;
    public static final String NAME = "chooseInvoiceTitle";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.t8 t8Var = (com.tencent.mm.plugin.appbrand.t8) lVar;
        Intent intent = new Intent();
        intent.putExtra("req_scene", 0);
        intent.putExtra("launch_from_appbrand", true);
        Activity activityP0 = t8Var.p0();
        if (activityP0 == null) {
            t8Var.a(i16, o("fail"));
        } else {
            ue.h.a(activityP0).f(new s4(this, t8Var, i16));
            oq4.l.o(activityP0, "address", ".ui.InvoiceListUI", intent, hashCode() & 65535, false);
        }
    }
}
