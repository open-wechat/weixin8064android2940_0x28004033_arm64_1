package com.tencent.mm.plugin.lite.jsapi.comms;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class s extends com.tencent.mm.plugin.lite.api.p {

    /* renamed from: g, reason: collision with root package name */
    public final int f135164g = hashCode() & 65535;

    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        int i16 = this.f135164g;
        com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiChooseLocation", "chooseLocation data: %s, requestCode: %d", jSONObject, Integer.valueOf(i16));
        Intent intent = new Intent();
        intent.putExtra("map_view_type", 8);
        intent.putExtra("type_tag", 4);
        if (jSONObject != null && jSONObject.has("latitude") && jSONObject.has("longitude")) {
            double dF = x8.F(jSONObject.optString("latitude"), 0.0d);
            double dF2 = x8.F(jSONObject.optString("longitude"), 0.0d);
            intent.putExtra("KPickPoiLat", dF);
            intent.putExtra("KPickPoiLong", dF2);
        }
        if (!(c() instanceof Activity)) {
            this.f134947f.a("invalid activity");
            return;
        }
        Activity activity = (Activity) c();
        if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).fa(activity, "android.permission.ACCESS_FINE_LOCATION", 64, "", "", new q(this, activity, intent))) {
            ue.h.a(activity).f(new r(this));
            oq4.l.n(activity, oa.b.LOCATION, ".ui.RedirectUI", intent, i16);
        }
    }
}
