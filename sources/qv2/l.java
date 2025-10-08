package qv2;

import android.webkit.JavascriptInterface;
import com.tencent.mm.plugin.webview.luggage.u1;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import zc.u0;

/* loaded from: classes6.dex */
public class l {
    @JavascriptInterface
    public void error(String str) {
        if (str == null) {
            return;
        }
        m2.e("MicroMsg.GameV8JsInterface", "js console error : %s", str);
    }

    @JavascriptInterface
    public void log(String str) {
        if (str == null) {
            return;
        }
        m2.j("MicroMsg.GameV8JsInterface", "js console log : %s", str);
    }

    @JavascriptInterface
    public void postMessage(String str) {
        if (str == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("pageId");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
            u0 u0Var = (u0) u1.f172597d.get(strOptString);
            if (u0Var == null) {
                m2.e("MicroMsg.GameV8JsInterface", "page is null, pageId : %s", strOptString);
                return;
            }
            String str2 = String.format("javascript:WxGameJsCoreBridge.invokeEvent(%s)", jSONObjectOptJSONObject.toString());
            m2.j("MicroMsg.GameV8JsInterface", "postMessage, js = %s", str2);
            u0Var.f443451i.f443429i.evaluateJavascript(str2, null);
        } catch (JSONException unused) {
        }
    }
}
