package i51;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o2;
import com.tencent.mm.sdk.platformtools.m2;
import j20.u;
import j20.x;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class h extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1039;
    public static final String NAME = "getGameLivePermission";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        c0 c0Var = (c0) lVar;
        if (!Boolean.valueOf(jb1.c.a(c0Var.I0())).booleanValue()) {
            C(c0Var, 0, g.GameLiveStatusErrCodeNotPermitted, i16);
            m2.j("MicroMsg.JsApiGetGameLivePermission", "not permitted", null);
            return;
        }
        if (((u) ((x) n0.c(x.class))).fa(c0Var.getAppId(), c0Var.I0().a0().f72851g).booleanValue()) {
            C(c0Var, 0, g.GameLiveStatusErrCodeIsLiving, i16);
            m2.j("MicroMsg.JsApiGetGameLivePermission", "is Living", null);
            return;
        }
        ((uw.e) ((vw.e) n0.c(vw.e.class))).getClass();
        if (o2.INSTANCE.S) {
            C(c0Var, 0, g.GameLiveStatusErrCodeVoipConflict, i16);
            m2.j("MicroMsg.JsApiGetGameLivePermission", "is voIPTalking", null);
        } else if (p41.b.f324142a.a().length <= 0) {
            C(c0Var, 1, g.GameLiveStatusErrCodeNormal, i16);
        } else {
            C(c0Var, 0, g.GameLiveStatusErrCodeCameraConfict, i16);
            m2.j("MicroMsg.JsApiGetGameLivePermission", "is Camera Capturing", null);
        }
    }

    public final void C(c0 c0Var, int i16, g gVar, int i17) {
        HashMap map = new HashMap();
        map.put("status", Integer.valueOf(i16));
        map.put("errCode", Integer.valueOf(gVar.f267023d));
        c0Var.a(i17, r("ok", map));
    }
}
