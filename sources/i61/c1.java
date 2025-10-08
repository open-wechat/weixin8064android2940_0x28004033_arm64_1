package i61;

import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class c1 extends com.tencent.mm.plugin.appbrand.jsapi.n0 {
    public static final int CTRL_INDEX = 520;
    public static final String NAME = "onVoIPChatInterrupted";

    public c1() {
        ib1.e.a(NAME);
    }

    public void x(vw.g gVar) {
        b1 b1Var;
        m2.j("MicroMsg.OpenVoice.OnVoIPChatInterruptedJsEvent", "hy: dispath reason: %s", gVar);
        HashMap map = new HashMap(2);
        switch (gVar) {
            case ReasonInterrupted:
                b1Var = new b1(this, "call interrupted due to native reason", -1000);
                break;
            case ReasonManual:
                b1Var = new b1(this, "user manually exit the call", -1000);
                break;
            case ReasonDevice:
                b1Var = new b1(this, "device start failed", -1000);
                break;
            case ReasonInCommingCall:
                b1Var = new b1(this, "in comming call", -2);
                break;
            case ReasonSessionUpdateFailed:
                b1Var = new b1(this, "session update failed", -1000);
                break;
            case ReasonWeappEnterBackground:
                b1Var = new b1(this, "current mini app entered background", -1);
                break;
            case ReasonWeappStopFromPassiveFloatBall:
                b1Var = new b1(this, "call interrupted due to close passive float ball", -3);
                break;
            default:
                b1Var = new b1(this, "unknown reason", -1000);
                break;
        }
        StringBuilder sb6 = new StringBuilder();
        String str = b1Var.f267194a;
        sb6.append(str);
        sb6.append(", room id: ");
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        sb6.append(o2.INSTANCE.X);
        map.put("errMsg", sb6.toString());
        map.put("errCode", Integer.valueOf(b1Var.f267195b));
        map.put(TPReportKeys.PlayerStep.PLAYER_REASON, str);
        t(map);
        m();
    }
}
