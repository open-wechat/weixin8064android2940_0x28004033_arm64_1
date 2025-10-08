package u51;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import ia1.d1;
import ia1.r1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class m extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = -2;
    private static final String NAME = "bindSocketToNetwork";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        String str2;
        if (lVar == null) {
            return;
        }
        if (jSONObject == null) {
            str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 101);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i16, u(str2, jSONObject2));
            return;
        }
        m2.j("MicroMsg.JsApiBindSocketToNetwork", "invoke, data: " + jSONObject, null);
        if (!kotlin.jvm.internal.o.b("wifi", jSONObject.optString("networkType"))) {
            m2.e("MicroMsg.JsApiBindSocketToNetwork", "invoke, not bind to wifi is denied now", null);
            str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str2 = str != null ? str : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 101);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            lVar.a(i16, u(str2, jSONObject3));
            return;
        }
        int iOptInt = jSONObject.optInt("socketFd", -1);
        if (iOptInt >= 0) {
            l lVar2 = new l(lVar, i16, this);
            m2.j("MicroMsg.BindSocketToNetworkLogic", "bindSocketToWifi, socketFd: " + iOptInt, null);
            r1.f268852h.b(new d1(lVar2, iOptInt));
            return;
        }
        m2.e("MicroMsg.JsApiBindSocketToNetwork", "invoke, socketFd is invalid", null);
        str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
        str2 = str != null ? str : "";
        String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject4 = new JSONObject();
        try {
            jSONObject4.put("errno", 101);
        } catch (Exception e18) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
        }
        lVar.a(i16, u(str2, jSONObject4));
    }
}
