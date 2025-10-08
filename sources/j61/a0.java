package j61;

import android.os.Bundle;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.AppBrandRuntimeWCAccessible;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class a0 extends r {

    /* renamed from: g */
    public static final s f277467g = new s(null);

    public static final Bundle D(a0 a0Var, JSONObject jSONObject) {
        a0Var.getClass();
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jSONObject.keys();
        kotlin.jvm.internal.o.f(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String strValueOf = String.valueOf(itKeys.next());
            Object objOpt = jSONObject.opt(strValueOf);
            if (objOpt instanceof Integer) {
                bundle.putInt(strValueOf, ((Number) objOpt).intValue());
            } else if (objOpt instanceof String) {
                bundle.putString(strValueOf, (String) objOpt);
            } else if (objOpt instanceof Long) {
                bundle.putLong(strValueOf, ((Number) objOpt).longValue());
            } else if (objOpt instanceof Boolean) {
                bundle.putBoolean(strValueOf, ((Boolean) objOpt).booleanValue());
            }
        }
        return bundle;
    }

    @Override // j61.r, com.tencent.mm.plugin.appbrand.jsapi.f
    /* renamed from: C */
    public void A(com.tencent.mm.plugin.appbrand.y service, JSONObject data, int i16) throws JSONException {
        JSONObject jSONObject;
        kotlin.jvm.internal.o.g(service, "service");
        kotlin.jvm.internal.o.g(data, "data");
        if (service.getRuntime() instanceof k6) {
            String strOptString = data.optString("url");
            try {
                jSONObject = data.getJSONObject("singlePageUiParams");
            } catch (JSONException unused) {
                jSONObject = null;
            }
            if (AppBrandRuntimeWCAccessible.e(service.getRuntime()) && jSONObject != null) {
                AppBrandRuntime runtime = service.getRuntime();
                kotlin.jvm.internal.o.e(runtime, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.AppBrandRuntimeWC");
                k6 k6Var = (k6) runtime;
                boolean zOptBoolean = jSONObject.optBoolean("halfEnable", k6Var.a0().D1.c());
                if (!k6Var.a0().D1.c() && zOptBoolean) {
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                    m2.e("MicroMsg.JsApiNavigateToWC", "\u6682\u65f6\u4e0d\u652f\u6301\u5168\u5c4f\u5207\u534a\u5c4f\uff0c\u9700\u8981\u5b9a\u5236\u5173\u95ed\u7684\u8f6c\u573a\u52a8\u753b", null);
                }
                if (jSONObject.has("halfEnable") || jSONObject.has("height") || jSONObject.has("enableFullScreenGesture") || jSONObject.has("autoFullScreenWhenTap") || jSONObject.has("usePushAnimation")) {
                    kotlin.jvm.internal.o.d(strOptString);
                    AppBrandRuntime runtime2 = service.getRuntime();
                    kotlin.jvm.internal.o.e(runtime2, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.AppBrandRuntimeWC");
                    k6 k6Var2 = (k6) runtime2;
                    k6Var2.M.a(new w(k6Var2, new z(this, jSONObject, k6Var2, strOptString, service, i16)));
                    service.getRuntime().n();
                    return;
                }
            }
        }
        super.A(service, data, i16);
    }
}
