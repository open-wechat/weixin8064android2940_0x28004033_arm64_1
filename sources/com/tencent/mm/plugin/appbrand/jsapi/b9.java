package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.Intent;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class b9 extends f {
    public static final int CTRL_INDEX = 642;
    public static final String NAME = "openWCCardHomePage";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        c0 c0Var = (c0) lVar;
        Activity activityU = c0Var.getRuntime().U();
        if (activityU == null) {
            c0Var.a(i16, o("fail:internal error invalid android context"));
        } else {
            oq4.l.j(activityU, "card", ".ui.v2.CardHomePageNewUI", new Intent(), null);
            c0Var.a(i16, o("ok"));
        }
    }
}
