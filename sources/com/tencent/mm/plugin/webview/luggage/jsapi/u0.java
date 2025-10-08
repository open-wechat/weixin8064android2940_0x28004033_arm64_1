package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.os.Bundle;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class u0 implements ru0.d {

    /* renamed from: d */
    public final /* synthetic */ q5 f172436d;

    /* renamed from: e */
    public final /* synthetic */ String f172437e;

    /* renamed from: f */
    public final /* synthetic */ x0 f172438f;

    public u0(x0 x0Var, q5 q5Var, String str) {
        this.f172438f = x0Var;
        this.f172436d = q5Var;
        this.f172437e = str;
    }

    @Override // ru0.d
    public boolean m6(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18, Bundle bundle) throws JSONException {
        ru0.d dVar;
        if (!z16) {
            this.f172438f.g(this.f172436d, "location_error");
            return true;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("longitude", f16);
            jSONObject.put("latitude", f17);
            jSONObject.put(TPReportKeys.Common.COMMON_NETWORK_SPEED, d16);
            jSONObject.put("accuracy", d17);
            jSONObject.put("type", this.f172437e);
            if (bundle != null) {
                jSONObject.put("indoor_building_id", bundle.getString("indoor_building_id"));
                jSONObject.put("indoor_building_floor", bundle.getString("indoor_building_floor"));
                jSONObject.put("indoor_building_type", bundle.getInt("indoor_building_type"));
            }
        } catch (JSONException unused) {
        }
        x0 x0Var = this.f172438f;
        q5 q5Var = this.f172436d;
        synchronized (x0Var) {
            x0Var.f172471e.unregisterReceiver(x0Var.f172479p);
            ru0.e eVar = x0Var.f172475i;
            if (eVar != null && (dVar = x0Var.f172476m) != null) {
                ((ru0.p) eVar).k(dVar);
            }
            com.tencent.mm.sdk.platformtools.q3 q3Var = x0Var.f172477n;
            if (q3Var != null) {
                q3Var.removeCallbacksAndMessages(null);
            }
            x0Var.f172476m = null;
            if (!x0Var.f172474h) {
                x0Var.f172474h = true;
                q5Var.a(null, jSONObject);
            }
        }
        return false;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        return false;
    }
}
