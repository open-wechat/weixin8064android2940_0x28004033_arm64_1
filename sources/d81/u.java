package d81;

import android.text.TextUtils;
import android.view.KeyEvent;
import com.tencent.mm.plugin.appbrand.jsruntime.c0;
import com.tencent.mm.plugin.appbrand.y;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class u extends c41.i {

    @Deprecated
    public static final int CTRL_INDEX = -2;

    @Deprecated
    public static final String NAME = "sendToHTMLVConsoleView";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        B((y) lVar, jSONObject, i16, null);
    }

    @Override // c41.i
    public int H(JSONObject data) {
        kotlin.jvm.internal.o.g(data, "data");
        return data.optInt("htmlId");
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public void B(y yVar, JSONObject jSONObject, int i16, c0 c0Var) throws JSONException {
        String str;
        String str2;
        if (yVar == null || jSONObject == null) {
            return;
        }
        try {
            KeyEvent.Callback callbackD = D(yVar, jSONObject);
            String strOptString = jSONObject.optString("data");
            kotlin.jvm.internal.o.e(callbackD, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.webview.HTMLWebViewContract.IView");
            ((com.tencent.mm.plugin.appbrand.jsapi.webview.o) callbackD).getController().postMessage(strOptString);
            str = TextUtils.isEmpty(null) ? "ok" : null;
            str2 = str != null ? str : "";
            String str3 = z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 0);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            yVar.E(i16, u(str2, jSONObject2), c0Var);
        } catch (IllegalArgumentException e17) {
            str = TextUtils.isEmpty(null) ? "fail:" + e17.getMessage() : null;
            str2 = str != null ? str : "";
            String str4 = z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 0);
            } catch (Exception e18) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            yVar.E(i16, u(str2, jSONObject3), c0Var);
        }
    }
}
