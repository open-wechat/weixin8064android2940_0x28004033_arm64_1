package j61;

import com.tencent.mm.plugin.appbrand.t8;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class t1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 417;
    public static final String NAME = "setTabBarStyle";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        h21.n nVarE = t8Var.getRuntime().P().e();
        s1 s1Var = new s1(this, t8Var, i16, jSONObject.optString("color", nVarE.f258250b), jSONObject.optString("selectedColor", nVarE.f258251c), jSONObject.optString("backgroundColor", nVarE.f258252d), jSONObject.optString("borderStyle", nVarE.f258253e));
        if (t8Var.getRuntime().o1()) {
            t8Var.getRuntime().e1(s1Var);
        } else {
            s1Var.run();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public boolean z() {
        return true;
    }
}
