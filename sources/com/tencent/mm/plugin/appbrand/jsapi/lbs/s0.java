package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class s0 implements ue.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t0 f76676a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t8 f76677b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f76678c;

    public s0(t0 t0Var, t8 t8Var, int i16) {
        this.f76676a = t0Var;
        this.f76677b = t8Var;
        this.f76678c = i16;
    }

    @Override // ue.l
    public final boolean a(int i16, int i17, Intent intent) throws JSONException {
        String str;
        String str2;
        t0 t0Var = this.f76676a;
        if (i16 != t0Var.f76680g) {
            return false;
        }
        int i18 = this.f76678c;
        t8 t8Var = this.f76677b;
        if (i17 != -1) {
            if (i17 != 0) {
                t0Var.getClass();
                str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
                str2 = str != null ? str : "";
                String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("errno", 4);
                } catch (Exception e16) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                }
                t8Var.a(i18, t0Var.u(str2, jSONObject));
                m2.e("MicroMsg.JsApiPrivateChoosePOI", "choose failed", null);
            } else {
                t0Var.getClass();
                String str4 = TextUtils.isEmpty(null) ? "cancel" : null;
                str2 = str4 != null ? str4 : "";
                String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("errno", 1);
                } catch (Exception e17) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
                }
                t8Var.a(i18, t0Var.u(str2, jSONObject2));
                m2.j("MicroMsg.JsApiPrivateChoosePOI", "choose canceled", null);
            }
            return true;
        }
        if (intent == null) {
            t0Var.getClass();
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 4);
            } catch (Exception e18) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            t8Var.a(i18, t0Var.u(str2, jSONObject3));
            return true;
        }
        HashMap map = new HashMap();
        int intExtra = intent.getIntExtra("get_poi_data_type", 0);
        map.put("type", Integer.valueOf(intExtra));
        if (intExtra == 1) {
            String stringExtra = intent.getStringExtra("get_city");
            if (stringExtra == null) {
                stringExtra = "";
            }
            map.put("city", stringExtra);
            String stringExtra2 = intent.getStringExtra("get_ad_code");
            map.put("adcode", stringExtra2 != null ? stringExtra2 : "");
            map.put("latitude", Float.valueOf(intent.getFloatExtra("get_lat", -1.0f)));
            map.put("longitude", Float.valueOf(intent.getFloatExtra("get_lng", -1.0f)));
        } else if (intExtra == 2) {
            String stringExtra3 = intent.getStringExtra("get_poi_name");
            if (stringExtra3 == null) {
                stringExtra3 = "";
            }
            map.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, stringExtra3);
            String stringExtra4 = intent.getStringExtra("get_poi_address");
            if (stringExtra4 == null) {
                stringExtra4 = "";
            }
            map.put("address", stringExtra4);
            String stringExtra5 = intent.getStringExtra("get_poi_classify_id");
            map.put("poiid", stringExtra5 != null ? stringExtra5 : "");
            map.put("latitude", Float.valueOf(intent.getFloatExtra("get_lat", -1.0f)));
            map.put("longitude", Float.valueOf(intent.getFloatExtra("get_lng", -1.0f)));
        }
        t0Var.getClass();
        String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
        map.put("errno", 0);
        t8Var.a(i18, t0Var.t("ok", map));
        return true;
    }
}
