package c41;

import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.plugin.appbrand.jsruntime.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;
import r41.y;

/* loaded from: classes8.dex */
public abstract class h extends i {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        B(lVar, jSONObject, i16, lVar.getF139120e());
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void B(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16, c0 c0Var) throws JSONException {
        t tVarE = E(lVar, jSONObject);
        if (tVarE != null) {
            lVar.p(new g(this, new WeakReference(tVarE), c0Var, lVar, i16, jSONObject));
            return;
        }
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
        return this instanceof y;
    }

    public boolean J() {
        return this instanceof r41.m;
    }

    public boolean K(t tVar, int i16, View view, JSONObject jSONObject) {
        return true;
    }

    public boolean L(t tVar, int i16, View view, JSONObject jSONObject, n nVar) {
        return true;
    }
}
