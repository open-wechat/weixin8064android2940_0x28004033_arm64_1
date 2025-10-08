package ed4;

import android.util.Base64;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.appbrand.jsapi.i6;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.voip.model.b3;
import com.tencent.mm.plugin.voip.model.c1;
import com.tencent.mm.plugin.voip.model.e3;
import com.tencent.mm.plugin.voip.model.g1;
import com.tencent.mm.plugin.voip.model.l1;
import com.tencent.mm.plugin.voip.model.v2protocal;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.LinkedList;
import wq4.ez2;
import wq4.nh5;
import wq4.oh5;
import wq4.tp6;
import wq4.up6;

/* loaded from: classes13.dex */
public class p implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f220557d;

    public p(q qVar) {
        this.f220557d = qVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws Throwable {
        String str2;
        com.tencent.mm.protobuf.g gVar;
        ez2 ez2Var;
        b3 b3Var;
        StringBuilder sb6 = new StringBuilder("Invite response:");
        sb6.append(i16);
        sb6.append(" errCode:");
        sb6.append(i17);
        sb6.append(" status:");
        q qVar = this.f220557d;
        sb6.append(qVar.f220548g.f166454a);
        nd4.d0.c("MicroMsg.NetSceneVoipInvite", sb6.toString());
        up6 up6Var = (up6) qVar.N();
        g1 g1Var = qVar.f220548g;
        l1 l1Var = g1Var.f166478x.Q1;
        l1Var.getClass();
        l1Var.I = System.currentTimeMillis();
        g1Var.E = false;
        tp6 tp6Var = (tp6) ((q) n1Var).f220545d.f66620a.f66594a;
        boolean z16 = yc4.v.fa().f166574a.f166401h == 2;
        boolean z17 = yc4.v.fa().f166574a.f166401h == 1;
        if (i17 != 238) {
            if (z16) {
                yc4.v.fa().e(up6Var.f411849d, up6Var.f411852g, tp6Var.f410936p);
                nd4.d0.b("MicroMsg.NetSceneVoipInvite", " steve:[simucall] new simul call invite response  return!, DO NOT use inviteresp info,  I'm callee!!");
                g1Var.f166480z.C(g1Var.f166478x.K);
                nd4.d0.b("MicroMsg.NetSceneVoipInvite", " danial:[simucall] new simul call invite response return! auto accept, I'm callee");
                return;
            }
            if (z17) {
                e3 e3Var = yc4.v.fa().f166574a;
                if ((e3Var.f166401h == 1) && (b3Var = e3Var.f166404k) != null) {
                    e3Var.d(b3Var.f166286d, b3Var.f166287e, 5, null, null, b3Var.f166283a);
                }
                nd4.d0.b("MicroMsg.NetSceneVoipInvite", " danial:[simucall] new simul call invite response  return!, send ack,  I'm caller!!");
            }
        }
        int i18 = g1Var.f166454a;
        if (i18 == 1) {
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - tp6Var.f410937q);
            LinkedList linkedList = tp6Var.f410929f;
            String str3 = linkedList.size() > 0 ? ((oh5) linkedList.get(0)).f406577d : "";
            i iVar = new i(up6Var.f411849d, up6Var.f411852g, str3, "", tp6Var.f410939s, 1, iCurrentTimeMillis, tp6Var.f410936p);
            nd4.d0.c("MicroMsg.NetSceneVoipInvite", "caller cancel before invite resp! send cancel invite, roomid " + up6Var.f411849d + " interval: " + iCurrentTimeMillis + " + inviteId:" + tp6Var.f410939s + " invitetype " + tp6Var.f410936p + " talker" + str3);
            iVar.O();
            return;
        }
        if (i18 != 2) {
            if (i17 != 238) {
                nd4.d0.b("MicroMsg.NetSceneVoipInvite", " invite response with error status:" + g1Var.f166454a + " should:2");
                return;
            }
            if (z16) {
                yc4.v.fa().f166575b.n(true, tp6Var.f410936p == 0);
                nd4.d0.b("MicroMsg.NetSceneVoipInvite", " danial:[simucall] resetStateMachine, isNewSimulCallee true");
            }
        }
        v2protocal v2protocalVar = g1Var.f166478x;
        v2protocalVar.N0 = up6Var.f411857o;
        v2protocalVar.O0 = up6Var.f411858p;
        v2protocalVar.P0 = up6Var.f411859q;
        v2protocalVar.Q0 = up6Var.f411860r;
        v2protocalVar.S0 = up6Var.f411863u;
        v2protocalVar.R0 = up6Var.B;
        v2protocalVar.f166843t1 = up6Var.C;
        v2protocalVar.E = up6Var.F;
        v2protocalVar.F = up6Var.K;
        v2protocalVar.U0 = up6Var.H;
        v2protocalVar.D = up6Var.f411864v;
        v2protocalVar.f166782J = up6Var.G;
        nh5 nh5Var = up6Var.L;
        if (nh5Var == null || (gVar = nh5Var.f405660f) == null) {
            nd4.d0.b("MicroMsg.NetSceneVoipInvite", "voip general strategy is null");
        } else {
            v2protocalVar.H = gVar.g();
            try {
                ez2Var = (ez2) new ez2().parseFrom(g1Var.f166478x.H);
            } catch (IOException unused) {
                nd4.d0.c("MicroMsg.NetSceneVoipInvite", "parse Voip general strategy fail");
                ez2Var = null;
            }
            if (ez2Var != null) {
                int i19 = ez2Var.f398638f;
                nd4.d0.a("MicroMsg.NetSceneVoipInvite", "steve:nSvrBaseBRTuneRatio1:" + i19);
                g1Var.f166478x.T0 = i19;
            }
        }
        nd4.d0.c("MicroMsg.NetSceneVoipInvite", "setSvrConfig onInviteResp: audioTsdfBeyond3G = " + g1Var.f166478x.N0 + ",audioTsdEdge = " + g1Var.f166478x.O0 + ",passthroughQosAlgorithm = " + g1Var.f166478x.P0 + ",fastPlayRepair = " + g1Var.f166478x.Q0 + ", audioDtx = " + g1Var.f166478x.S0 + ",switchtcpPktCnt = " + g1Var.f166478x.D + ",SvrCfgListV = " + g1Var.f166478x.R0 + ", setMaxBRForRelay=" + g1Var.f166478x.U0 + ",EnableDataAccept = " + g1Var.f166478x.f166843t1 + ",WifiScanInterval = " + g1Var.f166478x.f166782J + ",BaseBRTuneRatio=" + g1Var.f166478x.T0);
        g1Var.f166478x.V0 = up6Var.A;
        StringBuilder sb7 = new StringBuilder("inviteResp AudioAecMode5 = ");
        sb7.append(g1Var.f166478x.V0);
        nd4.d0.c("MicroMsg.NetSceneVoipInvite", sb7.toString());
        l1 l1Var2 = g1Var.f166478x.Q1;
        l1Var2.getClass();
        int iCurrentTimeMillis2 = (int) (System.currentTimeMillis() - l1Var2.H);
        l1Var2.g((long) iCurrentTimeMillis2);
        int iE = nd4.d0.e(a3.f181960a);
        if (i16 == 0) {
            v2protocal v2protocalVar2 = g1Var.f166478x;
            v2protocalVar2.f166832q = up6Var.f411849d;
            v2protocalVar2.f166841t = up6Var.f411852g;
            v2protocalVar2.f166838s = up6Var.f411853h;
            g1Var.D(4);
            g0.INSTANCE.q(11518, true, true, Integer.valueOf(yc4.v.fa().m()), Long.valueOf(yc4.v.fa().n()), Long.valueOf(yc4.v.fa().o()), 1, Integer.valueOf(iE), Integer.valueOf(iCurrentTimeMillis2));
            int i26 = up6Var.f411861s;
            if (i26 > 0) {
                long j16 = i26 * 1000;
                g1Var.T.c(j16, j16);
            }
            yc4.v.fa().f166574a.B.c(1000L, 1000L);
            g1Var.B();
            nd4.d0.c("MicroMsg.NetSceneVoipInvite", "invite ok, roomid =" + g1Var.f166478x.f166832q + ",memberid = " + g1Var.f166478x.f166838s + "VoipSyncInterval = " + up6Var.f411861s);
            g1Var.f166480z.onRoomReady();
            if (yc4.v.fa().f166574a != null) {
                yc4.v.fa().f166574a.getClass();
            }
            nd4.d0.j(yc4.v.fa().m(), yc4.v.fa().n(), 0, 1);
            return;
        }
        if (i16 != 4) {
            l1 l1Var3 = g1Var.f166478x.Q1;
            l1Var3.f166663a = 12;
            l1Var3.f166665b = i17;
            l1Var3.f166676m = 99;
            l1Var3.f166682s = 6;
            g0.INSTANCE.q(11518, true, true, Integer.valueOf(yc4.v.fa().m()), Long.valueOf(yc4.v.fa().n()), Long.valueOf(yc4.v.fa().o()), 9, Integer.valueOf(iE), Integer.valueOf(iCurrentTimeMillis2));
            g1Var.v(1, -9004, "", 3);
            return;
        }
        nd4.d0.c("MicroMsg.NetSceneVoipInvite", "RoomId in InviteResp: " + up6Var.f411849d + "," + up6Var.f411852g);
        if (i17 == 211) {
            str2 = null;
            l1 l1Var4 = g1Var.f166478x.Q1;
            l1Var4.f166663a = 12;
            l1Var4.f166676m = 12;
            g0.INSTANCE.q(11518, true, true, Integer.valueOf(yc4.v.fa().m()), Long.valueOf(yc4.v.fa().n()), Long.valueOf(yc4.v.fa().o()), 8, Integer.valueOf(iE), Integer.valueOf(iCurrentTimeMillis2));
        } else if (i17 != 241) {
            switch (i17) {
                case 233:
                    l1 l1Var5 = g1Var.f166478x.Q1;
                    l1Var5.f166663a = 12;
                    l1Var5.f166676m = 1;
                    g0.INSTANCE.q(11518, true, true, Integer.valueOf(yc4.v.fa().m()), Long.valueOf(yc4.v.fa().n()), Long.valueOf(yc4.v.fa().o()), 3, Integer.valueOf(iE), Integer.valueOf(iCurrentTimeMillis2));
                    break;
                case 234:
                    l1 l1Var6 = g1Var.f166478x.Q1;
                    l1Var6.f166663a = 13;
                    l1Var6.f166676m = 11;
                    g0.INSTANCE.q(11518, true, true, Integer.valueOf(yc4.v.fa().m()), Long.valueOf(yc4.v.fa().n()), Long.valueOf(yc4.v.fa().o()), 4, Integer.valueOf(iE), Integer.valueOf(iCurrentTimeMillis2));
                    break;
                case 235:
                    l1 l1Var7 = g1Var.f166478x.Q1;
                    l1Var7.f166663a = 13;
                    l1Var7.f166676m = 2;
                    g0.INSTANCE.q(11518, true, true, Integer.valueOf(yc4.v.fa().m()), Long.valueOf(yc4.v.fa().n()), Long.valueOf(yc4.v.fa().o()), 2, Integer.valueOf(iE), Integer.valueOf(iCurrentTimeMillis2));
                    break;
                case i6.CTRL_INDEX /* 236 */:
                    l1 l1Var8 = g1Var.f166478x.Q1;
                    l1Var8.f166663a = 12;
                    l1Var8.f166676m = 10;
                    g0.INSTANCE.q(11518, true, true, Integer.valueOf(yc4.v.fa().m()), Long.valueOf(yc4.v.fa().n()), Long.valueOf(yc4.v.fa().o()), 7, Integer.valueOf(iE), Integer.valueOf(iCurrentTimeMillis2));
                    break;
                case 237:
                    l1 l1Var9 = g1Var.f166478x.Q1;
                    l1Var9.f166663a = 13;
                    l1Var9.f166676m = 9;
                    g0.INSTANCE.q(11518, true, true, Integer.valueOf(yc4.v.fa().m()), Long.valueOf(yc4.v.fa().n()), Long.valueOf(yc4.v.fa().o()), 2, Integer.valueOf(iE), Integer.valueOf(iCurrentTimeMillis2));
                    break;
                case 238:
                    g1Var.f166462h = true;
                    g1Var.f166464j = false;
                    g1Var.f166463i = false;
                    v2protocal v2protocalVar3 = g1Var.f166478x;
                    v2protocalVar3.M0 = 0;
                    v2protocalVar3.L0 = 0;
                    g1Var.D(3);
                    v2protocal v2protocalVar4 = g1Var.f166478x;
                    v2protocalVar4.f166832q = up6Var.f411849d;
                    v2protocalVar4.f166841t = up6Var.f411852g;
                    v2protocalVar4.f166838s = up6Var.f411853h;
                    v2protocalVar4.R1 |= 1;
                    nd4.d0.c("MicroMsg.NetSceneVoipInvite", "steve:[simucall]: use old svr-based simulcall! iSimulCallStatus: " + g1Var.f166478x.R1);
                    g1Var.f166480z.G(tp6Var.f410936p);
                    return;
                default:
                    l1 l1Var10 = g1Var.f166478x.Q1;
                    l1Var10.f166663a = 12;
                    l1Var10.f166676m = 99;
                    g0.INSTANCE.q(11518, true, true, Integer.valueOf(yc4.v.fa().m()), Long.valueOf(yc4.v.fa().n()), Long.valueOf(yc4.v.fa().o()), 5, Integer.valueOf(iE), Integer.valueOf(iCurrentTimeMillis2));
                    break;
            }
            str2 = null;
        } else {
            str2 = null;
            m2.j("MicroMsg.NetSceneVoipInvite", "invite fail cuz server unavailable! reInvtieInterval is : " + up6Var.E + " seconds!", null);
            yc4.v.fa().f166585l = System.currentTimeMillis();
            if (up6Var.E != 0) {
                yc4.v.fa().f166586m = up6Var.E * 1000;
            } else {
                yc4.v.fa().f166586m = 30000L;
            }
        }
        g1Var.f166478x.Q1.f166665b = i17;
        String str4 = up6Var.M;
        String str5 = str4 != null ? new String(Base64.decode(str4, 0)) : str2;
        g1Var.H();
        c1 c1Var = g1Var.f166455a0;
        if (c1Var != null) {
            ((e3) c1Var).l(1, i17, str, -1, str5);
        }
    }
}
