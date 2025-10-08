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
public class b extends f {
    private static final int CTRL_INDEX = 1431;
    public static final String NAME = "clearEntryPagePath";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String appId = lVar.getAppId();
        m2.j("MicroMsg.JsApiClearEntryPagePath", "clearEntryPagePath invoke: %s", appId);
        if (!x8.K0(appId)) {
            lVar.u(new a(this, appId, lVar, i16));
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
