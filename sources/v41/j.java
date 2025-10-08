package v41;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class j extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 1450;
    private static final String NAME = "exitChatTool";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        t8 t8Var = (t8) lVar;
        m2.j("Luggage.JsApiExitChatTool", "openChatTool data: " + jSONObject, null);
        if (t8Var == null) {
            m2.s("Luggage.JsApiExitChatTool", "openChatTool fail, env is null", null);
            return;
        }
        wg0.a aVarI1 = t8Var.getRuntime().i1(g21.c.class);
        kotlin.jvm.internal.o.d(aVarI1);
        ((g) ((g21.c) aVarI1)).b();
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
        t8Var.a(i16, u(str, jSONObject2));
    }
}
