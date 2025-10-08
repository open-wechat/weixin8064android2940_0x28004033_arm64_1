package j61;

import com.tencent.mm.plugin.appbrand.page.p5;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class l0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 13;
    public static final String NAME = "redirectTo";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        String strOptString = jSONObject.optString("url");
        if (yVar.getRuntime().P().e().a(strOptString)) {
            yVar.a(i16, o("fail:can not redirect to a tab bar page"));
            return;
        }
        k0 k0Var = new k0(this, yVar, strOptString, jSONObject.optJSONObject("singlePageData"), i16);
        if ((yVar instanceof p5) || !yVar.getRuntime().o1()) {
            k0Var.run();
        } else {
            yVar.getRuntime().e1(k0Var);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public boolean z() {
        return true;
    }
}
