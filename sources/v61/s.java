package v61;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.y0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class s extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1321;
    public static final String NAME = "setAppSnapshotStrategy";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject data, int i16) throws JSONException {
        com.tencent.mm.plugin.appbrand.y env = (com.tencent.mm.plugin.appbrand.y) lVar;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        m2.j("MicroMsg.AppBrand.JsApiSetAppSnapshotStrategy", "invoke(" + env.getAppId() + ") data:" + data, null);
        boolean zOptBoolean = data.optBoolean("ignoreNative", false);
        int iC = zc1.z.c(data.optInt("shortEdge", 0));
        boolean zHas = data.has("frame");
        f0 f0Var = new f0();
        f0 f0Var2 = new f0();
        f0 f0Var3 = new f0();
        f0 f0Var4 = new f0();
        if (zHas) {
            JSONArray jSONArray = data.getJSONArray("frame");
            kotlin.jvm.internal.o.f(jSONArray, "getJSONArray(...)");
            if (jSONArray.length() >= 4) {
                f0Var.f292775d = zc1.z.c(jSONArray.getInt(0));
                f0Var2.f292775d = zc1.z.c(jSONArray.getInt(1));
                f0Var3.f292775d = zc1.z.c(jSONArray.getInt(2));
                f0Var4.f292775d = zc1.z.c(jSONArray.getInt(3));
            }
            if (f0Var3.f292775d <= 0 || f0Var4.f292775d <= 0) {
                String str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
                if (str == null) {
                    str = "";
                }
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("errno", 101);
                } catch (Exception e16) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                }
                env.a(i16, u(str, jSONObject));
                return;
            }
        }
        m2.j("MicroMsg.AppBrand.JsApiSetAppSnapshotStrategy", "invoke(" + env.getAppId() + ") ignoreNative:" + zOptBoolean + " x:" + f0Var.f292775d + " y:" + f0Var2.f292775d + " width:" + f0Var3.f292775d + " height:" + f0Var4.f292775d, null);
        kotlinx.coroutines.l.d(y0.b(), null, null, new r(env, zOptBoolean, i16, this, zHas, f0Var, f0Var3, f0Var2, f0Var4, iC, null), 3, null);
    }
}
