package j61;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class s0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 388;
    public static final String NAME = "setMenuStyle";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        if (jSONObject == null) {
            t8Var.a(i16, o("fail:data is null"));
            m2.e("MicroMsg.JsApiSetMenuStyle", "data is null", null);
            return;
        }
        String strOptString = jSONObject.optString("style");
        p5 pageView = t8Var.getRuntime().d0().getPageView();
        if (pageView == null) {
            t8Var.a(i16, o("fail view is null"));
            return;
        }
        if (strOptString.equalsIgnoreCase("dark")) {
            pageView.S = rd1.j0.BLACK;
        } else {
            if (!strOptString.equalsIgnoreCase("light")) {
                t8Var.a(i16, o("fail invalid style ".concat(strOptString)));
                m2.e("MicroMsg.JsApiSetMenuStyle", "fail invalid style %s", strOptString);
                return;
            }
            pageView.S = rd1.j0.WHITE;
        }
        t8Var.a(i16, o("ok"));
    }
}
