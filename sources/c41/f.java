package c41;

import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.plugin.appbrand.jsruntime.c0;
import com.tencent.mm.plugin.appbrand.page.ba;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.z;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class f extends i {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        B(lVar, jSONObject, i16, lVar.getF139120e());
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void B(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16, c0 c0Var) throws JSONException {
        if (x3.e()) {
            I(lVar, c0Var, jSONObject, i16);
        } else {
            x3.h(new e(this, lVar, c0Var, jSONObject, i16));
        }
    }

    public final void I(com.tencent.mm.plugin.appbrand.jsapi.l lVar, c0 c0Var, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        boolean zR;
        if (!lVar.c(k(), c0Var)) {
            lVar.a(i16, "fail:interrupted");
            return;
        }
        t tVarE = E(lVar, jSONObject);
        if (tVarE == null) {
            m2.s("MicroMsg.BaseRemoveViewJsApi", "invoke JsApi(%s) failed, component view is null", k());
            str = TextUtils.isEmpty("fail:ComponentView is null.") ? "fail:internal error" : "fail:ComponentView is null.";
            String str2 = z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i16, u(str, jSONObject2));
            return;
        }
        if (tVarE.getCustomViewContainer() == null) {
            m2.s("MicroMsg.BaseRemoveViewJsApi", "fail, component custom view container is null", null);
            str = TextUtils.isEmpty("fail:remove view failed") ? "fail:internal error" : "fail:remove view failed";
            String str3 = z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 4);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            lVar.a(i16, u(str, jSONObject3));
            return;
        }
        try {
            int iH = H(jSONObject);
            boolean zOptBoolean = jSONObject.optBoolean("independent", false);
            View viewO = ((ba) tVarE.q(zOptBoolean)).o(iH);
            if ((viewO instanceof CoverViewContainer) && jSONObject.has("draggable") && jSONObject.optBoolean("draggable", false)) {
                ((CoverViewContainer) viewO).getClass();
                CoverViewContainer.C.remove(Integer.valueOf(iH));
            }
            if (((ba) tVarE.q(zOptBoolean)).p(iH) != null) {
                zR = ((ba) tVarE.q(zOptBoolean)).r(iH);
                if (zR) {
                    zR = J(tVarE, iH, viewO, jSONObject);
                }
            } else {
                zR = false;
            }
            if (zR) {
                tVarE.q(zOptBoolean).a(iH);
            }
            m2.j("MicroMsg.BaseRemoveViewJsApi", "remove view(parentId : %s, viewId : %s, r : %s)", Integer.valueOf(jSONObject.optInt("parentId", 0)), Integer.valueOf(iH), Boolean.valueOf(zR));
            lVar.a(i16, q(null, zR ? f51.f.f225946a : f51.f.f225949d, null));
        } catch (JSONException e18) {
            m2.e("MicroMsg.BaseRemoveViewJsApi", "get viewId error. exception : %s", e18);
            str = TextUtils.isEmpty("fail:view id do not exist") ? "fail:internal error" : "fail:view id do not exist";
            String str4 = z.f182616a;
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("errno", 4);
            } catch (Exception e19) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e19);
            }
            lVar.a(i16, u(str, jSONObject4));
        }
    }

    public boolean J(t tVar, int i16, View view, JSONObject jSONObject) {
        return true;
    }
}
