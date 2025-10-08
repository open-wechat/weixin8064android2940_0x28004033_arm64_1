package c41;

import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.plugin.appbrand.page.ba;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import zc1.z;

/* loaded from: classes8.dex */
public abstract class i extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public void C(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) {
    }

    public final View D(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) {
        try {
            int iH = H(jSONObject);
            boolean zOptBoolean = jSONObject.optBoolean("independent", false);
            t tVarE = E(lVar, jSONObject);
            if (tVarE == null) {
                throw new IllegalArgumentException("ComponentView is null.");
            }
            View viewO = ((ba) tVarE.q(zOptBoolean)).o(iH);
            if (viewO != null) {
                return viewO;
            }
            m2.s("MicroMsg.BaseViewOperateJsApi", "get view by viewId(%s) return null.", Integer.valueOf(iH));
            throw new IllegalArgumentException("got 'null' when get view by the given viewId");
        } catch (JSONException unused) {
            throw new IllegalArgumentException("view id do not exist");
        }
    }

    public final t E(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) {
        k kVar = (k) lVar.B(k.class);
        if (kVar != null) {
            return kVar.E(lVar, jSONObject);
        }
        m2.e("MicroMsg.BaseViewOperateJsApi", "getComponentView NULL IComponentConverter", null);
        return null;
    }

    public float[] F(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject(jSONObject.optString("position"));
            float fH = z.h(jSONObject2, "left", 0.0f);
            float fH2 = z.h(jSONObject2, "top", 0.0f);
            float fH3 = z.h(jSONObject2, "width", 0.0f);
            float fH4 = z.h(jSONObject2, "height", 0.0f);
            float f16 = Float.NaN;
            if (!TextUtils.isEmpty("zIndex")) {
                double dOptDouble = jSONObject.optDouble("zIndex", Float.NaN);
                if (!Double.isNaN(dOptDouble)) {
                    f16 = (float) dOptDouble;
                }
            }
            return new float[]{fH, fH2, fH3, fH4, f16};
        } catch (Exception unused) {
            return null;
        }
    }

    public Boolean G(JSONObject jSONObject) {
        return null;
    }

    public int H(JSONObject jSONObject) {
        throw new JSONException("viewId do not exist, override the method getViewId(data).");
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public boolean z() {
        return true;
    }
}
