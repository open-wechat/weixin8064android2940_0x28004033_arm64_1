package y41;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.f;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsapi.re;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class b extends f {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "stopCollectInvokeCost";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        if (lVar == null) {
            return;
        }
        m2.j("MicroMsg.JsApiStopCollectInvokeCost", "env.invokeCostManager:" + lVar.getInvokeCostManager() + " invoke data:" + jSONObject + " stop", null);
        re invokeCostManager = lVar.getInvokeCostManager();
        if (invokeCostManager != null) {
            synchronized (invokeCostManager) {
                m2.j("Luggage.JsInvokeCostManager", invokeCostManager + " stop", null);
                invokeCostManager.f77985b = true;
            }
        }
        String str = TextUtils.isEmpty(null) ? "ok" : null;
        if (str == null) {
            str = "";
        }
        String str2 = z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 0);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        lVar.a(i16, u(str, jSONObject2));
    }
}
