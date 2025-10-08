package j61;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.utils.n4;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class w1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 1066;
    private static final String NAME = "setVisualEffectOnCapture";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        n4 n4Var;
        String str;
        String str2;
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        if (yVar == null) {
            return;
        }
        String strOptString = jSONObject != null ? jSONObject.optString("visualEffect", LiteAppCenter.FRAMEWORK_TYPE_NONE) : null;
        m2.j("MicroMsg.AppBrand.JsApiSetVisualEffectOnCapture", "invoke, visualEffect: " + strOptString, null);
        AppBrandRuntime runtime = yVar.getRuntime();
        if (runtime == null) {
            m2.s("MicroMsg.AppBrand.SafeScreenShotRecordSwitcher", "get, runtime is null", null);
            n4Var = null;
        } else {
            n4Var = runtime.K1;
        }
        if (n4Var == null) {
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            yVar.a(i16, u(str2, jSONObject2));
            return;
        }
        if (kotlin.jvm.internal.o.b(strOptString, "hidden")) {
            ((rd5.t0) rd5.t0.f344539d).B(new u1(n4Var));
            str = TextUtils.isEmpty(null) ? "ok" : null;
            str2 = str != null ? str : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 0);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            yVar.a(i16, u(str2, jSONObject3));
            return;
        }
        if (!kotlin.jvm.internal.o.b(strOptString, LiteAppCenter.FRAMEWORK_TYPE_NONE)) {
            str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str2 = str != null ? str : "";
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("errno", 101);
            } catch (Exception e18) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            yVar.a(i16, u(str2, jSONObject4));
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new v1(n4Var));
        str = TextUtils.isEmpty(null) ? "ok" : null;
        str2 = str != null ? str : "";
        String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject5 = new JSONObject();
        try {
            jSONObject5.put("errno", 0);
        } catch (Exception e19) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e19);
        }
        yVar.a(i16, u(str2, jSONObject5));
    }
}
