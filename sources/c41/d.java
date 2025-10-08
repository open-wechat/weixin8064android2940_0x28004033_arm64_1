package c41;

import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.plugin.appbrand.jsruntime.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import org.json.JSONException;
import org.json.JSONObject;
import r41.u;

/* loaded from: classes8.dex */
public abstract class d extends i {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        B(lVar, jSONObject, i16, lVar.getF139120e());
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void B(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16, c0 c0Var) throws JSONException {
        t tVarE = E(lVar, jSONObject);
        if (tVarE != null) {
            n nVar = new n(lVar, i16);
            C(tVarE, jSONObject);
            tVarE.p(new b(this, tVarE, c0Var, nVar, jSONObject));
            return;
        }
        m2.s("MicroMsg.BaseInsertViewJsApi", "invoke JsApi(%s) failed, component view is null", k());
        String str = TextUtils.isEmpty("fail:ComponentView is null.") ? "fail:internal error" : "fail:ComponentView is null.";
        String str2 = z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 4);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        lVar.a(i16, u(str, jSONObject2));
    }

    public boolean I() {
        return this instanceof r41.p;
    }

    public boolean J() {
        return this instanceof r41.p;
    }

    public View K(t tVar, JSONObject jSONObject) {
        throw new IllegalStateException("inflateView must be inflated." + this);
    }

    public View L(t tVar, JSONObject jSONObject, int i16) {
        return K(tVar, jSONObject);
    }

    public boolean M() {
        return this instanceof u;
    }

    public void N(t tVar, int i16, View view, JSONObject jSONObject) {
    }

    public void O(t tVar, int i16, View view, JSONObject jSONObject, n nVar) {
    }
}
