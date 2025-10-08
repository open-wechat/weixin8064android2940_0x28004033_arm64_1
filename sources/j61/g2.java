package j61;

import com.tencent.mm.plugin.appbrand.page.p5;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class g2 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 150;
    public static final String NAME = "switchTab";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        String strOptString = jSONObject.optString("url");
        if (!yVar.getRuntime().P().e().a(strOptString)) {
            yVar.a(i16, o("fail:can not switch to non-TabBar page"));
            return;
        }
        f2 f2Var = new f2(this, yVar, strOptString, i16);
        if ((yVar instanceof p5) || !yVar.getRuntime().o1()) {
            f2Var.run();
        } else {
            yVar.getRuntime().e1(f2Var);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public boolean z() {
        return true;
    }
}
