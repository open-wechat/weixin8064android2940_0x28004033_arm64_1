package gd;

import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class b extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 585;
    public static final String NAME = "hideSplashScreen";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        m2.j("MicroMsg.JsApiHideSplashScreen", "hideSplashScreen jsApi", null);
        if (!D()) {
            t8Var.a(i16, o("ok"));
            C(t8Var);
        } else {
            if (t8Var.getRuntime() == null) {
                t8Var.a(i16, o("fail"));
                return;
            }
            t8Var.getRuntime().m0();
            C(t8Var);
            t8Var.a(i16, o("ok"));
        }
    }

    public void C(t8 t8Var) {
    }

    public boolean D() {
        return false;
    }
}
