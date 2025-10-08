package j31;

import com.tencent.mm.plugin.appbrand.jsapi.f;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import l31.t;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class e extends f {
    public static final int CTRL_INDEX = 688;
    public static final String NAME = "reportCanvasData";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        c0 c0Var = (c0) lVar;
        m2.j("MicroMsg.JsApiReportCanvasData", "hy: request report canvas data", null);
        String strOptString = jSONObject.optString("eventInfo");
        int iOptInt = jSONObject.optInt("viewId", 0);
        if (c0Var.l0() == null || c0Var.l0().P0(l31.a.class) == null) {
            m2.s("MicroMsg.JsApiReportCanvasData", "hy: current is not game", null);
            return;
        }
        l31.e eVar = ((t) ((l31.a) c0Var.l0().P0(l31.a.class))).f295526x;
        if (eVar != null) {
            eVar.f295517c.postToWorker(new l31.c(eVar, iOptInt, strOptString));
        } else {
            m2.e("MicroMsg.JsApiReportCanvasData", "hy: guard is null!", null);
        }
    }
}
