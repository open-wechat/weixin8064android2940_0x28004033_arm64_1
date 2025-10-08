package cp1;

import com.tencent.mm.autogen.events.CollectRcvVoiceEvent;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.r0;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.j3;
import ep1.g2;
import ep1.u;
import ep1.v;
import java.util.Map;
import nt0.ac;
import nt0.kc;
import yy0.j1;

/* loaded from: classes10.dex */
public class e implements ac {
    @Override // nt0.ac
    public void D0(p0 p0Var) {
        if (bp1.f.ga().ma() == null) {
            m2.s("PayMsgListener", "func[onRecieveMsg] payerMsgMgr null", null);
            return;
        }
        String strG = j1.g(p0Var.f66635a.f395287h);
        v vVarMa = bp1.f.ga().ma();
        long j16 = p0Var.f66635a.f395291o;
        vVarMa.getClass();
        if (x8.K0(strG)) {
            return;
        }
        Map mapC = da.c(strG, "sysmsg", null);
        int iO = x8.O((String) mapC.get(".sysmsg.paymsg.PayMsgType"), 0);
        if (iO != 9 && iO != 26 && iO != 50) {
            m2.j("MicroMsg.CollectPayerMsgMgr", "Not ftf collect msg type, ignore; type=" + iO, null);
            return;
        }
        g2 g2Var = new g2();
        String str = (String) mapC.get(".sysmsg.paymsg.username");
        if (str == null) {
            str = "";
        }
        g2Var.f222753d = str;
        g2Var.f222755f = x8.F((String) mapC.get(".sysmsg.paymsg.fee"), 0.0d) / 100.0d;
        String str2 = (String) mapC.get(".sysmsg.paymsg.feetype");
        if (str2 == null) {
            str2 = "";
        }
        g2Var.f222756g = str2;
        g2Var.f222757h = x8.O((String) mapC.get(".sysmsg.paymsgtimestamp"), (int) x8.i1());
        String str3 = (String) mapC.get(".sysmsg.paymsg.transid");
        if (str3 == null) {
            str3 = "";
        }
        g2Var.f222754e = str3;
        String str4 = (String) mapC.get(".sysmsg.paymsg.displayname");
        if (str4 == null) {
            str4 = "";
        }
        g2Var.f222760n = str4;
        g2Var.f222758i = x8.O((String) mapC.get(".sysmsg.paymsg.scene"), 1);
        g2Var.f222759m = x8.O((String) mapC.get(".sysmsg.paymsg.status"), 0);
        g2Var.f222762p = iO;
        String str5 = (String) mapC.get(".sysmsg.paymsg.outtradeno");
        if (str5 == null) {
            str5 = "";
        }
        g2Var.f222761o = str5;
        String str6 = (String) mapC.get(".sysmsg.paymsg.type");
        if (str6 == null) {
            str6 = "";
        }
        g2Var.f222763q = str6;
        String str7 = (String) mapC.get(".sysmsg.paymsg.headimgurl");
        if (str7 == null) {
            str7 = "";
        }
        g2Var.f222764r = str7;
        String str8 = (String) mapC.get(".sysmsg.paymsg.voice_content");
        if (str8 == null) {
            str8 = "";
        }
        String str9 = (String) mapC.get(".sysmsg.paymsg.expire_voice_timestamp");
        String str10 = str9 != null ? str9 : "";
        int iO2 = x8.O((String) mapC.get(".sysmsg.paymsg.need_failover"), 1);
        m2.j("MicroMsg.CollectPayerMsgMgr", "func[onResvMsg] final content:%s", strG);
        for (u uVar : vVarMa.f222869d) {
            if (uVar != null) {
                uVar.k5(g2Var);
            }
        }
        if (g2Var.f222759m == 1) {
            CollectRcvVoiceEvent collectRcvVoiceEvent = new CollectRcvVoiceEvent();
            int iRound = (int) Math.round(g2Var.f222755f * 100.0d);
            j3 j3Var = collectRcvVoiceEvent.f51417g;
            j3Var.f213232a = iRound;
            j3Var.f213233b = g2Var.f222756g;
            j3Var.f213235d = g2Var.f222763q;
            j3Var.f213234c = g2Var.f222761o;
            j3Var.f213236e = kc.c() - (j16 * 1000);
            j3Var.f213237f = 1;
            j3Var.f213238g = str8;
            j3Var.f213239h = str10;
            if (iO2 == 0) {
                j3Var.f213240i = false;
            } else {
                j3Var.f213240i = true;
            }
            collectRcvVoiceEvent.e();
        }
    }

    @Override // nt0.ac
    public void U0(r0 r0Var) {
    }
}
