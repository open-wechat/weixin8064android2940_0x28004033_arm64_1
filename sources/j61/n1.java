package j61;

import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.pointers.PBool;
import com.tencent.mm.ui.tools.o3;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class n1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 389;
    public static final String NAME = "setTabBarBadge";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        t8 t8Var = (t8) lVar;
        try {
            int i17 = jSONObject.getInt(oa.b.INDEX);
            String strOptString = jSONObject.optString("type", LiteAppCenter.FRAMEWORK_TYPE_NONE);
            String strOptString2 = jSONObject.optString("badgeValue", "");
            String strOptString3 = jSONObject.optString("badgeColor", "");
            String strOptString4 = jSONObject.optString("badgeTextColor", "");
            PBool pBool = new PBool();
            pBool.value = false;
            a45.f fVar = new a45.f(strOptString2);
            fVar.f1005g = o3.MODE_CHINESE_AS_2;
            fVar.f1004f = 0;
            fVar.f1003e = 4;
            fVar.f999a = true;
            fVar.d(new l1(this, pBool));
            m1 m1Var = new m1(this, t8Var, i16, i17, strOptString, pBool.value ? "\u2026" : strOptString2, strOptString3, strOptString4);
            if (t8Var.getRuntime().o1()) {
                t8Var.getRuntime().e1(m1Var);
            } else {
                m1Var.run();
            }
        } catch (Exception unused) {
            t8Var.a(i16, o("fail"));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public boolean z() {
        return true;
    }
}
