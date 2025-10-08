package i61;

import android.os.SystemClock;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o2;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.z1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class n0 extends s {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "join1v1VoIPChat";

    public n0() {
        ib1.e.a(NAME);
    }

    @Override // i61.s, i61.q0
    public void F(com.tencent.mm.plugin.appbrand.service.c0 c0Var, JSONObject jSONObject, int i16) throws JSONException {
        if (jSONObject == null) {
            c0Var.a(i16, o("fail:data is null or nil"));
            return;
        }
        b41.c cVarR3 = b41.e.f11854e.R3(b41.d.f11850g, new f0(this, c0Var));
        if (cVarR3 instanceof b41.a) {
            m2.e("MicroMsg.OpenVoice.JsApiJoin1v1VoIPChat", "can not join voip chat now, message:%s", ((b41.a) cVarR3).f11845a);
            HashMap map = new HashMap();
            C(map, D(-10086, -7));
            c0Var.a(i16, r(String.format("fail: %d, %d, can not join voip chat now", -10086, -7), map));
            return;
        }
        this.f267273v = c0Var.getAppId();
        I(c0Var);
        no1.b bVarG = G(c0Var, jSONObject);
        if (bVarG == null) {
            c0Var.a(i16, o("fail: param error!"));
            this.f267276y = false;
            return;
        }
        bVarG.f312969c = "wx766655dab8fe851b";
        m2.j("MicroMsg.OpenVoice.JsApiJoin1v1VoIPChat", "hy: appId:" + this.f267273v + ", data:" + jSONObject.toString(), null);
        this.f267275x = 0;
        boolean z16 = x8.f182599a;
        this.f267274w = SystemClock.elapsedRealtime();
        j1 j1VarB = j1.b();
        p5 p5Var = this.f267259g;
        int i17 = this.f267260h;
        j1VarB.f267225a = p5Var;
        j1VarB.f267226b = i17;
        m2.j("MicroMsg.OpenVoice.OpenVoiceCapsuleBarBlinkManager", "init, roomType:%d", Integer.valueOf(i17));
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        o2 o2Var = o2.INSTANCE;
        g0 g0Var = new g0(this, bVarG, c0Var, i16);
        h0 h0Var = new h0(this, c0Var, bVarG);
        i0 i0Var = new i0(this, c0Var);
        j0 j0Var = new j0(this, c0Var);
        k0 k0Var = new k0(this, c0Var);
        l0 l0Var = new l0(this, c0Var);
        m0 m0Var = new m0(this, c0Var);
        o2Var.getClass();
        m2.j("MicroMsg.OpenVoice.OpenVoiceService", "jd: trigger join room. %s, %s, %d, %d, %d", bVarG.f312968b, bVarG.f312969c, Long.valueOf(bVarG.f312981o), Integer.valueOf(bVarG.f312967a), Integer.valueOf(bVarG.f312974h));
        o2Var.m(new z1(o2Var, bVarG, g0Var, h0Var, i0Var, j0Var, k0Var, l0Var, m0Var));
        m2.j("MicroMsg.OpenVoice.JsApiJoin1v1VoIPChat", "hy: JsApiJoin1v1VoIPChat callbackId:" + i16, null);
    }
}
