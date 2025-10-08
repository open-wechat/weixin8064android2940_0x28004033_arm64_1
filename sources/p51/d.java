package p51;

import com.tencent.mm.plugin.appbrand.jsapi.f;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class d extends f {
    private static final int CTRL_INDEX = 423;
    private static final String NAME = "sendRedPacket";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        c0 c0Var = (c0) lVar;
        if (jSONObject == null) {
            m2.j("MicroMsg.JsApiSendRedPacket", "data is null", null);
            HashMap map = new HashMap();
            map.put("errCode", -1);
            c0Var.a(i16, r("fail:system error {{data is null}}", map));
            return;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("scope");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            new c(this, c0Var, c0Var.m0(h7.class), jSONObject, i16).d();
            return;
        }
        m2.j("MicroMsg.JsApiSendRedPacket", "scope is nil", null);
        HashMap map2 = new HashMap();
        map2.put("errCode", -1);
        c0Var.a(i16, r("fail:system error {{scope is nil}}", map2));
    }
}
