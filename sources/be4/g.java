package be4;

import com.tencent.mm.network.r0;
import com.tencent.mm.plugin.appbrand.jsapi.pay.e2;
import com.tencent.mm.plugin.voip_cs.model.a;
import com.tencent.mm.plugin.voip_cs.ui.VoipCSMainUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import nd4.d0;
import rg0.j1;
import wq4.vj6;

/* loaded from: classes13.dex */
public class g extends r0 {
    public g(VoipCSMainUI voipCSMainUI) {
    }

    @Override // com.tencent.mm.network.s0
    public void onNetworkChange(int i16) {
        if (com.tencent.mm.plugin.voip_cs.model.g.fa().f167207n == 2) {
            if (i16 == 4 || i16 == 6) {
                com.tencent.mm.plugin.voip_cs.model.l lVarFa = com.tencent.mm.plugin.voip_cs.model.g.fa();
                lVarFa.getClass();
                a aVar = com.tencent.mm.plugin.voip_cs.model.g.da().f444390a;
                if (lVarFa.f167209p == 0) {
                    lVarFa.f167209p = aVar.f166811j;
                }
                int iE = d0.e(a3.f181960a);
                if (iE != lVarFa.f167209p) {
                    m2.j("MicroMsg.voipcs.VoipCSService", "steve: onVoipLocalNetTypeChange: local network type change from " + lVarFa.f167209p + " to " + iE, null);
                    try {
                        byte[] bArr = new byte[4];
                        bArr[0] = (byte) iE;
                        int appCmd = aVar.setAppCmd(301, bArr, 4);
                        if (appCmd < 0) {
                            m2.j("MicroMsg.voipcs.VoipCSService", "steve:[ENGINE]IMVQQEngine::SetAppCmd[EMethodSetLocalNetType] update local network type" + iE + "fail:" + appCmd + ", [roomid=" + aVar.f166838s + ", roomkey=" + aVar.f166841t + "]", null);
                        }
                        vj6 vj6Var = new vj6();
                        vj6Var.f412584d = 3;
                        vj6Var.f412585e = new com.tencent.mm.protobuf.g(bArr, 0, 1);
                        aVar.SendRUDP(vj6Var.toByteArray(), vj6Var.toByteArray().length);
                    } catch (Exception unused) {
                        m2.e("MicroMsg.voipcs.VoipCSService", "onVoipLocalNetTypeChange Error", null);
                    }
                    lVarFa.f167209p = iE;
                }
                com.tencent.mm.plugin.voip_cs.model.l lVarFa2 = com.tencent.mm.plugin.voip_cs.model.g.fa();
                lVarFa2.getClass();
                m2.j("MicroMsg.voipcs.VoipCSService", "now doRedirect+,csroomId:" + com.tencent.mm.plugin.voip_cs.model.g.da().f444390a.f166835r + "roomkey:" + com.tencent.mm.plugin.voip_cs.model.g.da().f444390a.f166841t, null);
                j1.d().a(e2.CTRL_INDEX, lVarFa2);
                a aVar2 = com.tencent.mm.plugin.voip_cs.model.g.da().f444390a;
                j1.d().g(new ae4.d(aVar2.f166835r, aVar2.f166841t));
            }
        }
    }
}
