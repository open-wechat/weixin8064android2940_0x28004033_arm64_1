package t51;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.jsapi.native_navigator.NativeDataChannel$WxaToNative$CallbackDataToNativeMessage;
import com.tencent.mm.plugin.appbrand.y;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class f extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 1145;
    private static final String NAME = "callbackDataToNative";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        String str2;
        AppBrandRuntime runtime;
        y yVar = (y) lVar;
        if (jSONObject == null || jSONObject.length() <= 0) {
            if (yVar != null) {
                str = TextUtils.isEmpty(null) ? "fail:invalid data" : null;
                str2 = str != null ? str : "";
                String str3 = z.f182616a;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("errno", 0);
                } catch (Exception e16) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                }
                yVar.a(i16, u(str2, jSONObject2));
                return;
            }
            return;
        }
        if (yVar == null || (runtime = yVar.getRuntime()) == null) {
            if (yVar != null) {
                str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
                str2 = str != null ? str : "";
                String str4 = z.f182616a;
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("errno", 4);
                } catch (Exception e17) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
                }
                yVar.a(i16, u(str2, jSONObject3));
                return;
            }
            return;
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String str5 = runtime.f70470m;
        kotlin.jvm.internal.o.f(str5, "getAppId(...)");
        df0.a.b(new NativeDataChannel$WxaToNative$CallbackDataToNativeMessage(str5, string), new q(), null);
        if (!a3.q()) {
            m2.j("MicroMsg.NativeDataChannel", "callbackDataToNative, in appbrand process, notify again", null);
            r rVar = r.f361573a;
            String str6 = runtime.f70470m;
            kotlin.jvm.internal.o.f(str6, "getAppId(...)");
            rVar.a(str6, string);
        }
        str = TextUtils.isEmpty(null) ? "ok" : null;
        str2 = str != null ? str : "";
        String str7 = z.f182616a;
        JSONObject jSONObject4 = new JSONObject();
        try {
            jSONObject4.put("errno", 0);
        } catch (Exception e18) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
        }
        yVar.a(i16, u(str2, jSONObject4));
    }
}
