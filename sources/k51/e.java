package k51;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;
import rd5.t0;

/* loaded from: classes6.dex */
public class e extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 910;
    public static final String NAME = "checkHandoffEnabled";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        c0 c0Var = (c0) lVar;
        m2.j("MicroMsg.JsApiCheckHandoffEnabled", "invoke JsApiCheckHandoffEnabled", null);
        HashMap map = new HashMap();
        boolean zOptBoolean = jSONObject.optBoolean("showToast", true);
        int iA = d.a("MicroMsg.JsApiCheckHandoffEnabled", c0Var.getAppId(), c0Var.I0().a0().f28816z);
        if (iA != 0) {
            if (zOptBoolean && iA < 5 && iA > 1) {
                Context f139119d = c0Var.getF139119d();
                String string = c0Var.getF139119d().getString(d.f286314c[iA]);
                ((t0) t0.f344539d).B(new c(f139119d, string));
            }
            map.put("errCode", Integer.valueOf(iA));
            map.put("isEnabled", Boolean.FALSE);
        } else {
            map.put("isEnabled", Boolean.TRUE);
        }
        c0Var.a(i16, r("ok", map));
    }
}
