package i61;

import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o2;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class u0 extends q0 {
    public static final int CTRL_INDEX = 780;
    public static final String NAME = "subscribeVoIPMembers";

    public u0() {
        ib1.e.a(NAME);
    }

    @Override // i61.q0
    public void F(com.tencent.mm.plugin.appbrand.service.c0 c0Var, JSONObject jSONObject, int i16) {
        if (jSONObject == null) {
            c0Var.a(i16, o("fail:data is null or nil"));
            return;
        }
        m2.j("MicroMsg.OpenVoice.JsApiSubscribeVoIPMembers", "hy: appId:" + c0Var.getAppId() + ", parmas:" + jSONObject.toString(), null);
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        o2 o2Var = o2.INSTANCE;
        t0 t0Var = new t0(this, c0Var, i16);
        o2Var.getClass();
        o2Var.m(new com.tencent.mm.plugin.cloudvoip.cloudvoice.service.j1(o2Var, t0Var, jSONObject));
    }
}
