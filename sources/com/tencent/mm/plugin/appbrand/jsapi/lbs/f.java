package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class f extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 103;
    public static final String NAME = "chooseLocation";

    /* renamed from: g, reason: collision with root package name */
    public final int f76623g = je.a.a(this);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        m2.j("MicroMsg.JsApiChooseLocation", "chooseLocation data:%s", jSONObject);
        Intent intent = new Intent();
        intent.putExtra("map_view_type", 8);
        intent.putExtra("type_tag", 4);
        if (jSONObject != null && jSONObject.has("latitude") && jSONObject.has("longitude")) {
            double dF = x8.F(jSONObject.optString("latitude"), 0.0d);
            double dF2 = x8.F(jSONObject.optString("longitude"), 0.0d);
            intent.putExtra("KPickPoiLat", dF);
            intent.putExtra("KPickPoiLong", dF2);
        }
        Activity activityP0 = t8Var.p0();
        if (activityP0 == null) {
            t8Var.a(i16, o("fail:internal error invalid android context"));
            m2.e("MicroMsg.JsApiChooseLocation", "mmActivity is null, invoke fail!", null);
        } else {
            ue.h.a(activityP0).f(new e(this, t8Var, i16));
            oq4.l.n(activityP0, oa.b.LOCATION, ".ui.RedirectUI", intent, this.f76623g);
        }
    }
}
