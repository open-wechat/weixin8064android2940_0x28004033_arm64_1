package k51;

import android.content.Context;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;
import rd5.t0;

/* loaded from: classes6.dex */
public class f extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 903;
    public static final String NAME = "startHandoff";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        c0 c0Var = (c0) lVar;
        m2.j("MicroMsg.JsApiStartHandoff", "invoke startHandoff", null);
        HashMap map = new HashMap();
        int iA = d.a("MicroMsg.JsApiStartHandoff", c0Var.getAppId(), c0Var.I0().a0().f28816z);
        if (iA != 0) {
            map.put("errCode", Integer.valueOf(iA));
            if (iA < 5 && iA > 1) {
                Context f139119d = c0Var.getF139119d();
                String string = c0Var.getF139119d().getString(d.f286314c[iA]);
                ((t0) t0.f344539d).B(new c(f139119d, string));
            }
        } else {
            String strOptString = jSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH, "");
            int iOptInt = jSONObject.optInt("actionId", 0);
            if (iOptInt != 1 && iOptInt != 2) {
                m2.e("MicroMsg.JsApiStartHandoff", "  actionId from forehand is wrong!! it is not 1 or 2", null);
            }
            c0Var.I0().j2().a(strOptString, iOptInt + 2);
            Context f139119d2 = c0Var.getF139119d();
            ((t0) t0.f344539d).B(new b(f139119d2));
        }
        if (iA == 0) {
            c0Var.a(i16, o("ok"));
            return;
        }
        if (iA == 2) {
            c0Var.a(i16, r("fail:invalid login", map));
            return;
        }
        if (iA == 3) {
            c0Var.a(i16, r("fail:low version", map));
        } else if (iA == 4) {
            c0Var.a(i16, r("fail:empty xclient data or pc not supported", map));
        } else {
            map.put("errCode", 0);
            c0Var.a(i16, r("fail:unknown reason", map));
        }
    }
}
