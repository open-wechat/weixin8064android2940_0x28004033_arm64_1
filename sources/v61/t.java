package v61;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import org.json.JSONException;
import org.json.JSONObject;
import vn.w0;

/* loaded from: classes6.dex */
public final class t extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "setSecuritySnapshotStrategy";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject data, int i16) throws JSONException {
        String str;
        String str2;
        String str3;
        c0 service = (c0) lVar;
        kotlin.jvm.internal.o.g(service, "service");
        kotlin.jvm.internal.o.g(data, "data");
        boolean zOptBoolean = data.optBoolean("enabledSnapshot", false);
        long jOptLong = data.optLong("snapshotIntervalMillis", 2000L);
        int iOptInt = data.optInt("shortEdge", 300);
        m2.j("MicroMsg.AppBrand.JsApiSetSecuritySnapshotStrategy", "invoke(" + service.getAppId() + ") data:" + data, null);
        if (iOptInt <= 0) {
            str3 = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str2 = str3 != null ? str3 : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 101);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            service.a(i16, u(str2, jSONObject));
            return;
        }
        if (!zOptBoolean) {
            str = null;
            m2.j("MicroMsg.AppBrand.JsApiSetSecuritySnapshotStrategy", "invoke(" + service.getAppId() + ") call stop()", null);
            a0 a0VarQ2 = service.I0().q2();
            if (a0VarQ2 != null) {
                a0VarQ2.b(true);
            }
        } else {
            if (!w0.q()) {
                m2.e("MicroMsg.AppBrand.JsApiSetSecuritySnapshotStrategy", "not support in 32bit device", null);
                str3 = TextUtils.isEmpty(null) ? "fail forbidden" : null;
                str2 = str3 != null ? str3 : "";
                String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("errno", 0);
                } catch (Exception e17) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
                }
                service.a(i16, u(str2, jSONObject2));
                return;
            }
            e0 e0Var = (e0) n0.c(e0.class);
            d0 d0Var = d0.clicfg_android_appbrand_security_detect_snapshot;
            String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (!((oy1.e) e0Var).Na(d0Var, false)) {
                String str7 = TextUtils.isEmpty(null) ? "fail forbidden" : null;
                str2 = str7 != null ? str7 : "";
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("errno", 0);
                } catch (Exception e18) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
                }
                service.a(i16, u(str2, jSONObject3));
                return;
            }
            if (jOptLong <= 0) {
                String str8 = TextUtils.isEmpty(null) ? "fail invalid snapshotIntervalMillis" : null;
                str2 = str8 != null ? str8 : "";
                JSONObject jSONObject4 = new JSONObject();
                try {
                    jSONObject4.put("errno", 0);
                } catch (Exception e19) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e19);
                }
                service.a(i16, u(str2, jSONObject4));
                return;
            }
            m2.j("MicroMsg.AppBrand.JsApiSetSecuritySnapshotStrategy", "invoke(" + service.getAppId() + ") call start()", null);
            a0 a0VarQ22 = service.I0().q2();
            if (a0VarQ22 != null) {
                a0VarQ22.a(jOptLong, zc1.z.c(iOptInt));
            }
            str = null;
        }
        String str9 = TextUtils.isEmpty(str) ? "ok" : str;
        str2 = str9 != null ? str9 : "";
        String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject5 = new JSONObject();
        try {
            jSONObject5.put("errno", 0);
        } catch (Exception e26) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e26);
        }
        service.a(i16, u(str2, jSONObject5));
    }
}
