package c51;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.jsapi.f;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import d14.c;
import java.util.Map;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import ph5.c1;
import q90.f5;
import q90.g;
import r90.q3;
import r90.w4;

/* loaded from: classes4.dex */
public final class a extends f {
    public static final int CTRL_INDEX = 867;
    public static final String NAME = "getDeviceInfo";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        String strD;
        ia1.a aVar;
        String strQ8 = ((g) ((q3) n0.c(q3.class))).q8();
        ((g) ((q3) n0.c(q3.class))).fa();
        String str = null;
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("waidPkg");
            ((f5) ((w4) n0.c(w4.class))).getClass();
            SnsMethodCalculate.markStartTimeMs("getAppWaid", "com.tencent.mm.feature.sns.WaidHelperService");
            strD = c.d(strOptString);
            SnsMethodCalculate.markEndTimeMs("getAppWaid", "com.tencent.mm.feature.sns.WaidHelperService");
            o.f(strD, "getAppWaid(...)");
            m2.j("MicroMsg.AppBrand.JsApiGetDeviceInfo", "waidPkg=" + strOptString, null);
        } else {
            strD = "";
        }
        String strDa = ((g) ((q3) n0.c(q3.class))).da();
        if (lVar != null && (aVar = (ia1.a) lVar.b(ia1.a.class)) != null) {
            str = aVar.B;
        }
        m2.j("MicroMsg.AppBrand.JsApiGetDeviceInfo", "getDeviceInfo, oaid:" + strQ8 + ", imei:, waid:" + strD, "ua:" + str);
        g0.INSTANCE.y(1896, 20);
        Map mapJ = c1.j(new oh5.l("oaid", strQ8), new oh5.l("imei", ""), new oh5.l("waid", strD), new oh5.l("devIdInfo", strDa), new oh5.l("ua", str));
        if (lVar != null) {
            lVar.a(i16, r("ok", mapJ));
        }
    }
}
