package j61;

import com.tencent.mm.plugin.appbrand.page.p5;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class r extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 14;
    public static final String NAME = "navigateTo";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    /* renamed from: C */
    public void A(com.tencent.mm.plugin.appbrand.y yVar, JSONObject jSONObject, int i16) {
        String strOptString = jSONObject.optString("url");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("singlePageData");
        if (yVar.getRuntime().P().e().a(strOptString)) {
            yVar.a(i16, o("fail:can not navigate to a tab bar page"));
            return;
        }
        q qVar = new q(this, yVar, i16, strOptString, jSONObjectOptJSONObject);
        if ((yVar instanceof p5) || !yVar.getRuntime().o1()) {
            qVar.run();
        } else {
            yVar.getRuntime().e1(qVar);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public boolean z() {
        return true;
    }
}
