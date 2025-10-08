package j61;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.math.BigDecimal;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class p0 extends com.tencent.mm.plugin.appbrand.jsapi.z0 {
    private static final int CTRL_INDEX = 413;
    public static final String NAME = "scrollWebviewTo";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) {
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        p5 p5VarL0 = yVar instanceof p5 ? (p5) yVar : yVar instanceof t8 ? ((t8) yVar).l0() : null;
        if (p5VarL0 == null) {
            return o("fail:page don't exist");
        }
        long jOptLong = jSONObject.optLong("duration", 300L);
        if (!jSONObject.has("scrollTop")) {
            return o("fail:invalid data");
        }
        try {
            p5VarL0.p(new o0(this, p5VarL0, Math.round(zc1.z.f() * new BigDecimal(jSONObject.getString("scrollTop")).floatValue()), jOptLong));
            return o("ok");
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrand.Jsapi_scrollWebviewTo", "opt scrollTop, e = %s", e16);
            String message = e16.getMessage();
            boolean z16 = x8.f182599a;
            if (message == null) {
                message = "";
            }
            return o("fail:invalid data ".concat(message));
        }
    }
}
