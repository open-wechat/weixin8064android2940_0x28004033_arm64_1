package n61;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.jsapi.f;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.report.quality.f1;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class a extends f {
    private static final int CTRL_INDEX = -2;
    private static final String NAME = "appendRuntimeContext";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String strOptString;
        String str;
        String str2;
        JSONObject jSONObject2;
        t8 t8Var = (t8) lVar;
        if (jSONObject != null) {
            try {
                strOptString = jSONObject.optString("data");
            } catch (Throwable th6) {
                if (t8Var != null) {
                    str = TextUtils.isEmpty(null) ? "ok" : null;
                    str2 = str != null ? str : "";
                    String str3 = z.f182616a;
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        jSONObject3.put("errno", 0);
                    } catch (Exception e16) {
                        m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                    }
                    t8Var.a(i16, u(str2, jSONObject3));
                }
                throw th6;
            }
        } else {
            strOptString = null;
        }
        if (strOptString != null) {
            AppBrandRuntime runtime = t8Var != null ? t8Var.getRuntime() : null;
            k6 k6Var = runtime instanceof k6 ? (k6) runtime : null;
            f1 f1Var = k6Var != null ? k6Var.F2 : null;
            if (f1Var != null) {
                f1Var.f83105b = strOptString;
            }
            if (t8Var == null) {
                return;
            }
            str = TextUtils.isEmpty(null) ? "ok" : null;
            str2 = str != null ? str : "";
            String str4 = z.f182616a;
            jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 0);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
        } else {
            if (t8Var == null) {
                return;
            }
            str = TextUtils.isEmpty(null) ? "ok" : null;
            str2 = str != null ? str : "";
            String str5 = z.f182616a;
            jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 0);
            } catch (Exception e18) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
        }
        t8Var.a(i16, u(str2, jSONObject2));
    }
}
