package s91;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.jsapi.f;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.y;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import t91.i;
import t91.r;

/* loaded from: classes8.dex */
public final class e extends f {
    public static final int CTRL_INDEX = 1278;
    public static final String NAME = "postMessageToMagicBrushFrame";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject data, int i16) throws JSONException {
        String str;
        String str2;
        com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.a aVarM2;
        i iVar;
        y env = (y) lVar;
        o.g(env, "env");
        o.g(data, "data");
        if (!data.has("frameId")) {
            str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str2 = str != null ? str : "";
            String str3 = z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 101);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            env.a(i16, u(str2, jSONObject));
            return;
        }
        int iOptInt = data.optInt("frameId", 0);
        String strOptString = data.optString(StateEvent.Name.MESSAGE);
        int iOptInt2 = data.optInt("biz");
        AppBrandRuntime runtime = env.getRuntime();
        k6 k6Var = runtime instanceof k6 ? (k6) runtime : null;
        if (k6Var == null || (aVarM2 = k6Var.m2()) == null || (iVar = (i) ((com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.b) aVarM2).f80807c.get(iOptInt2)) == null) {
            env.a(i16, o("fail biz instance not found"));
            return;
        }
        t91.z zVar = (t91.z) iVar;
        zVar.e(new r(zVar, strOptString, iOptInt));
        str = TextUtils.isEmpty(null) ? "ok" : null;
        str2 = str != null ? str : "";
        String str4 = z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 0);
        } catch (Exception e17) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
        }
        env.a(i16, u(str2, jSONObject2));
    }
}
