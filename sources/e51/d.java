package e51;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.f;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class d extends f {
    private static final int CTRL_INDEX = 1430;
    public static final String NAME = "setEntryPagePath";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String strOptString = jSONObject.optString("entryPagePath");
        String appId = lVar.getAppId();
        m2.j("MicroMsg.JsApiSetEntryPagePath", "setEntryPagePath value:%s appId %s", strOptString, appId);
        if (!x8.K0(appId)) {
            lVar.u(new c(this, strOptString, appId, lVar, i16));
            return;
        }
        String str = TextUtils.isEmpty(null) ? "fail:invalid appid" : null;
        if (str == null) {
            str = "";
        }
        String str2 = z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 1005);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        lVar.a(i16, u(str, jSONObject2));
    }
}
