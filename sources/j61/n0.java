package j61;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class n0 extends com.tencent.mm.plugin.appbrand.jsapi.f {

    @Deprecated
    public static final int CTRL_INDEX = -2;

    @Deprecated
    public static final String NAME = "rewriteRoute";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        if (yVar == null) {
            return;
        }
        String strOptString = jSONObject != null ? jSONObject.optString("url") : null;
        if (strOptString == null || strOptString.length() == 0) {
            yVar.a(i16, o("fail:invalid data"));
            return;
        }
        int iOptInt = jSONObject != null ? jSONObject.optInt("webviewId", 0) : 0;
        String strOptString2 = jSONObject != null ? jSONObject.optString("lastOpenType", "") : null;
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        m2.j("Luggage.WXA.JsApiRewriteRoute", "invoke rewriteRoute, data:" + jSONObject + " webviewId:" + iOptInt + ", url:" + strOptString + " openType:" + strOptString2, null);
        yVar.p(new m0(yVar, iOptInt, strOptString, strOptString2, i16, this));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public boolean z() {
        return true;
    }
}
