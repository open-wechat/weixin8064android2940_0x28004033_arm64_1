package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class g0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 38;
    public static final String NAME = "openLocation";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        Intent intentC = C(jSONObject);
        if (intentC == null) {
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        Context context = lVar.getContext();
        if (context == null) {
            lVar.a(i16, o("fail:internal error invalid android context"));
        } else {
            oq4.l.j(context, oa.b.LOCATION, ".ui.RedirectUI", intentC, null);
            lVar.a(i16, o("ok"));
        }
    }

    public final Intent C(JSONObject jSONObject) {
        m2.j("MicroMsg.JsApiOpenLocation", "data:%s", jSONObject);
        try {
            float fK = x8.K(jSONObject.optString("latitude"), 0.0f);
            float fK2 = x8.K(jSONObject.optString("longitude"), 0.0f);
            int iO = 0;
            if (Math.abs(fK) <= 90.0f && Math.abs(fK2) <= 180.0f) {
                String strC = com.tencent.mm.plugin.appbrand.utils.s0.c(jSONObject.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME));
                String strC2 = com.tencent.mm.plugin.appbrand.utils.s0.c(jSONObject.optString("address"));
                try {
                    iO = x8.O(jSONObject.optString("scale"), 0);
                } catch (Exception unused) {
                }
                Intent intent = new Intent();
                intent.putExtra("map_view_type", 10);
                intent.putExtra("kwebmap_slat", fK);
                intent.putExtra("kwebmap_lng", fK2);
                if (iO > 0) {
                    intent.putExtra("kwebmap_scale", iO);
                }
                intent.putExtra("kPoiName", strC);
                intent.putExtra("Kwebmap_locaion", strC2);
                return intent;
            }
            m2.s("MicroMsg.JsApiOpenLocation", "lat: %f or lng: %f value is error!", Float.valueOf(fK), Float.valueOf(fK2));
        } catch (Exception unused2) {
        }
        return null;
    }
}
