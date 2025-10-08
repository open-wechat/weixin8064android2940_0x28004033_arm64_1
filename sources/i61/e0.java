package i61;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class e0 extends q0 {
    public static final int CTRL_INDEX = 877;
    public static final String NAME = "hasJoinVoIPChat";

    @Override // i61.q0
    public void F(com.tencent.mm.plugin.appbrand.service.c0 c0Var, JSONObject jSONObject, int i16) {
        m2.j("MicroMsg.OpenVoice.JsApiHasJoinVoIPChat", NAME, null);
        zh1.x xVarDa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da();
        if (xVarDa != null) {
            xVarDa.d(new d0(this, c0Var, i16));
            return;
        }
        m2.e("MicroMsg.OpenVoice.JsApiHasJoinVoIPChat", "IFloatBallService is null", null);
        HashMap map = new HashMap();
        map.put("join", Boolean.FALSE);
        c0Var.a(i16, r("ok", map));
    }
}
