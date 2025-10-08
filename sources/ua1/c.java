package ua1;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.jsapi.f;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.y0;
import org.json.JSONException;
import org.json.JSONObject;
import v41.g;

/* loaded from: classes8.dex */
public class c extends f {
    private static final int CTRL_INDEX = 1468;
    private static final String NAME = "getChatForwardMaterials";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        a aVar;
        String str;
        String str2;
        t8 t8Var = (t8) lVar;
        m2.j("Luggage.JsApiGetChatForwardMaterials", "getChatForwardMaterials data: " + jSONObject, null);
        if (t8Var == null) {
            m2.s("Luggage.JsApiGetChatForwardMaterials", "getChatForwardMaterials fail, env is null", null);
            return;
        }
        if (jSONObject == null) {
            m2.s("Luggage.JsApiGetChatForwardMaterials", "getChatForwardMaterials fail, data is null", null);
            str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str2 = str != null ? str : "";
            String str3 = z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 101);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            t8Var.a(i16, u(str2, jSONObject2));
            return;
        }
        AppBrandRuntime runtime = t8Var.getRuntime();
        if (runtime != null) {
            aVar = (a) runtime.Y(a.class);
            if (aVar == null) {
                aVar = new a();
                runtime.l(aVar);
            }
        } else {
            aVar = null;
        }
        o.d(aVar);
        ta1.f fVar = aVar.f371634d;
        if (fVar == null) {
            m2.s("Luggage.JsApiGetChatForwardMaterials", "materialData is null, return", null);
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str4 = z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 4);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            t8Var.a(i16, u(str2, jSONObject3));
            return;
        }
        String str5 = fVar.f362813e;
        if (!o.b(str5, "chat")) {
            m2.s("Luggage.JsApiGetChatForwardMaterials", "materialOrigin is " + str5 + ", return", null);
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str6 = z.f182616a;
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("errno", 4);
            } catch (Exception e18) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            t8Var.a(i16, u(str2, jSONObject4));
            return;
        }
        boolean zOptBoolean = jSONObject.optBoolean("needGroupOpenID", false);
        g21.c cVar = (g21.c) t8Var.getRuntime().i1(g21.c.class);
        o.d(cVar);
        g gVar = (g) cVar;
        String strD = gVar.d();
        int i17 = gVar.f378228g;
        boolean z16 = i17 == 3 || i17 == 4;
        if (!x8.K0(strD)) {
            kotlinx.coroutines.l.d(y0.b(), null, null, new b(zOptBoolean, z16, strD, fVar, t8Var, i16, this, null), 3, null);
            return;
        }
        m2.s("Luggage.JsApiGetChatForwardMaterials", "sendToUserName is null, return", null);
        str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
        str2 = str != null ? str : "";
        String str7 = z.f182616a;
        JSONObject jSONObject5 = new JSONObject();
        try {
            jSONObject5.put("errno", 4);
        } catch (Exception e19) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e19);
        }
        t8Var.a(i16, u(str2, jSONObject5));
    }
}
