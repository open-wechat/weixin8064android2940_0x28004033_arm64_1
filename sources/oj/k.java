package oj;

import bv4.n0;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import java.util.Map;
import r53.b4;

/* loaded from: classes.dex */
public final class k implements b4 {
    @Override // r53.b4
    public void Y(String str, Map values, p0 addMsgInfo) {
        kotlin.jvm.internal.o.g(values, "values");
        kotlin.jvm.internal.o.g(addMsgInfo, "addMsgInfo");
        if (kotlin.jvm.internal.o.b(str, "admsg")) {
            int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_ad_push_msg_clear_day_threshold, 7);
            n nVar = n.f320210a;
            b bVarB = nVar.b();
            if (bVarB != null) {
                bVarB.delete("AdvertisePushDBInfo", "timestamp<?", new String[]{"" + ((System.currentTimeMillis() / 1000) - (((iSa * 24) * 60) * 60))});
            }
            a aVar = new a();
            aVar.J0(String.valueOf(addMsgInfo.f66635a.f395294r));
            aVar.R0(r9.f395291o);
            String str2 = (String) values.get(".sysmsg.opcode");
            aVar.Q0(str2 != null ? Integer.parseInt(str2) : 0);
            String str3 = (String) values.get(".sysmsg.message.aid");
            aVar.K0(str3 != null ? Long.parseLong(str3) : 0L);
            String str4 = (String) values.get(".sysmsg.message.slotid");
            aVar.O0(str4 != null ? Long.parseLong(str4) : 0L);
            String str5 = (String) values.get(".sysmsg.message.op_time");
            aVar.L0(str5 != null ? Long.parseLong(str5) : 0L);
            aVar.P0((String) values.get(".sysmsg.message.traceid"));
            b bVarB2 = nVar.b();
            if (bVarB2 != null) {
                bVarB2.insertNotify(aVar, false);
            }
            m2.j("MicroMsg.MagicADPushMsgLogic", "get newXmlReceived," + values, null);
            g0.INSTANCE.c(27059, Long.valueOf(aVar.I0()), Integer.valueOf(aVar.G0()), Long.valueOf(aVar.y0()), Long.valueOf(aVar.E0()), Long.valueOf(aVar.D0()));
        }
    }
}
