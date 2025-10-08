package i61;

import android.os.SystemClock;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class c extends q0 {
    public static final int CTRL_INDEX = 517;
    public static final String NAME = "exitVoIPChat";

    public c() {
        ib1.e.a(NAME);
    }

    @Override // i61.q0
    public void F(com.tencent.mm.plugin.appbrand.service.c0 c0Var, JSONObject jSONObject, int i16) {
        m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceExitVoIPChat", "hy: invoke JsApiCloudVoiceExitVoIPChat", null);
        j1.b().c();
        String appId = c0Var.getAppId();
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        o2.INSTANCE.j(new b(this, jElapsedRealtime, appId, c0Var, i16), vw.g.ReasonManual);
    }
}
