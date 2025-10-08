package p51;

import com.tencent.mm.plugin.appbrand.jsapi.f;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;
import jd.g;
import jd.o;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class b extends f {
    private static final int CTRL_INDEX = 424;
    private static final String NAME = "openRedPacket";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws ExecutionException, InterruptedException {
        t8 t8Var = (t8) lVar;
        if (jSONObject == null) {
            m2.j("MicroMsg.JsApiOpenRedPacket", "data is null", null);
            HashMap map = new HashMap();
            map.put("errCode", -1);
            t8Var.a(i16, r("fail:system error {{data is null}}", map));
            return;
        }
        if (x8.K0(jSONObject.optString("redPacketId", null))) {
            m2.j("MicroMsg.JsApiOpenRedPacket", "redPacketId is nil", null);
            HashMap map2 = new HashMap();
            map2.put("errCode", -1);
            t8Var.a(i16, r("fail:system error {{redPacketId is nil}}", map2));
            return;
        }
        p5 p5VarL0 = t8Var.l0();
        if (p5VarL0 != null) {
            g gVar = (g) p5VarL0.P0(g.class);
            if (gVar != null) {
                ((o) gVar).S(true, true, null);
            }
            new a(this, t8Var, p5VarL0, jSONObject, i16).d();
            return;
        }
        m2.j("MicroMsg.JsApiOpenRedPacket", "associated page view is null!!", null);
        HashMap map3 = new HashMap();
        map3.put("errCode", -1);
        t8Var.a(i16, r("fail:system error {{associated page view is null}}", map3));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public boolean z() {
        return true;
    }
}
