package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Context;
import com.tencent.mm.R;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class d9 extends f {
    public static final int CTRL_INDEX = 247;
    public static final String NAME = "openDeliveryList";

    /* renamed from: g, reason: collision with root package name */
    public static final String f76020g = "https://" + com.tencent.mm.sdk.platformtools.w9.a(R.string.fy9) + "/bizmall/expressentry";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.t8 t8Var = (com.tencent.mm.plugin.appbrand.t8) lVar;
        String strOptString = jSONObject.optString("query");
        if (com.tencent.mm.sdk.platformtools.x8.K0(strOptString)) {
            t8Var.a(i16, o("fail"));
            return;
        }
        String str = f76020g + strOptString;
        p1 p1Var = new p1();
        p1Var.f77611b = true;
        p1Var.f77610a = true;
        p1Var.f77612c = t8Var;
        Context f139119d = t8Var.getF139119d();
        if (f139119d == null) {
            t8Var.a(i16, o("fail"));
        } else {
            ((q1) t8Var.B(q1.class)).B(f139119d, str, "", p1Var);
            t8Var.a(i16, o("ok"));
        }
    }
}
