package af;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class l {
    public static boolean a(com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        String str2;
        if (!j0Var.k().contains("operate")) {
            return false;
        }
        String strOptString = jSONObject.optString("type");
        if (x8.K0(strOptString) || !strOptString.equalsIgnoreCase("exitPictureInPicture")) {
            return false;
        }
        AppBrandRuntime runtime = lVar instanceof com.tencent.mm.plugin.appbrand.jsapi.c0 ? ((com.tencent.mm.plugin.appbrand.jsapi.c0) lVar).getRuntime() : null;
        if (runtime == null) {
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i16, j0Var.u(str2, jSONObject2));
            return true;
        }
        com.tencent.mm.plugin.appbrand.pip.o0 o0VarE0 = runtime.e0();
        if (o0VarE0 == null) {
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 4);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            lVar.a(i16, j0Var.u(str2, jSONObject3));
            return true;
        }
        int iOrdinal = o0VarE0.g(jSONObject.optInt("viewId")).ordinal();
        if (iOrdinal == 1) {
            str = TextUtils.isEmpty(null) ? "fail:exiting picture in picture mode now" : null;
            str2 = str != null ? str : "";
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("errno", 1107008);
            } catch (Exception e18) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            lVar.a(i16, j0Var.u(str2, jSONObject4));
            return true;
        }
        if (iOrdinal != 2) {
            str = TextUtils.isEmpty(null) ? "ok" : null;
            str2 = str != null ? str : "";
            String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject5 = new JSONObject();
            try {
                jSONObject5.put("errno", 0);
            } catch (Exception e19) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e19);
            }
            lVar.a(i16, j0Var.u(str2, jSONObject5));
            return true;
        }
        str = TextUtils.isEmpty(null) ? "fail:not in picture in picture mode now" : null;
        str2 = str != null ? str : "";
        String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject6 = new JSONObject();
        try {
            jSONObject6.put("errno", 1107007);
        } catch (Exception e26) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e26);
        }
        lVar.a(i16, j0Var.u(str2, jSONObject6));
        return true;
    }
}
