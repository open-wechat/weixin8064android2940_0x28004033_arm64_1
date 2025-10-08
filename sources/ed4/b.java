package ed4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.voip.model.g1;
import com.tencent.mm.plugin.voip.model.l1;
import com.tencent.mm.plugin.voip.model.v2protocal;
import rg0.j1;
import wq4.bq6;
import wq4.jo6;
import wq4.nh5;

/* loaded from: classes13.dex */
public class b implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f220535d;

    public b(c cVar) {
        this.f220535d = cVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws Throwable {
        com.tencent.mm.protobuf.g gVar;
        nh5 nh5Var;
        com.tencent.mm.protobuf.g gVar2;
        com.tencent.mm.protobuf.g gVar3;
        c cVar = this.f220535d;
        String str2 = cVar.f220537h;
        StringBuilder sb6 = new StringBuilder("ack response:");
        sb6.append(i16);
        sb6.append(" errCode:");
        sb6.append(i17);
        sb6.append(" status:");
        g1 g1Var = cVar.f220548g;
        sb6.append(g1Var.f166454a);
        nd4.d0.c(str2, sb6.toString());
        l1 l1Var = g1Var.f166478x.Q1;
        l1Var.getClass();
        l1Var.g((int) (System.currentTimeMillis() - l1Var.K));
        l1 l1Var2 = g1Var.f166478x.Q1;
        l1Var2.getClass();
        l1Var2.L = System.currentTimeMillis();
        int i18 = g1Var.f166454a;
        String str3 = cVar.f220537h;
        if (i18 == 1) {
            nd4.d0.c(str3, "reject ok!");
            return;
        }
        if (i18 != 3 && (i18 != 4 || g1Var.f166462h)) {
            nd4.d0.b(str3, "ack response not within WAITCONNECT, ignored.");
            return;
        }
        nd4.d0.c(str3, "current status:" + g1Var.f166454a + " isCanSendData:" + g1Var.f166462h);
        if (i16 == 0 || i16 == 4) {
            jo6 jo6Var = (jo6) cVar.N();
            nd4.d0.c(str3, "ack cur roomid " + g1Var.f166478x.f166832q + " ack resp roomid " + jo6Var.f402589d);
            v2protocal v2protocalVar = g1Var.f166478x;
            int i19 = v2protocalVar.f166832q;
            if (i19 != 0) {
                long j16 = v2protocalVar.f166841t;
                if (j16 != 0 && (i19 != jo6Var.f402589d || j16 != jo6Var.f402590e)) {
                    nd4.d0.c(str3, "ack resp ignore invalid roomid, cur roomid " + g1Var.f166478x.f166832q + " ack resp roomid " + jo6Var.f402589d);
                    return;
                }
            }
            if (i16 == 4) {
                l1 l1Var3 = v2protocalVar.Q1;
                l1Var3.f166663a = 12;
                l1Var3.f166665b = i17;
                g1Var.v(1, i17, "", -1);
                return;
            }
            v2protocalVar.f166843t1 = jo6Var.f402601s;
            int i26 = jo6Var.f402602t;
            v2protocalVar.f166849v1 = i26;
            if (i26 > 0) {
                v2protocalVar.f166846u1 = true;
            }
            if (jo6Var.f402593h != 1) {
                nd4.d0.c(str3, "onVoipAckResp: do not use preconnect");
                return;
            }
            g1Var.f166464j = true;
            v2protocalVar.L0 = 1;
            v2protocalVar.f166832q = jo6Var.f402589d;
            v2protocalVar.f166841t = jo6Var.f402590e;
            v2protocalVar.f166838s = jo6Var.f402591f;
            v2protocalVar.E = jo6Var.f402596n;
            v2protocalVar.F = jo6Var.f402599q;
            v2protocalVar.f166782J = jo6Var.f402597o;
            v2protocalVar.R0 = jo6Var.f402603u;
            v2protocalVar.D = jo6Var.f402594i;
            nd4.d0.c(str3, "ack ok, roomid =" + g1Var.f166478x.f166832q + ",memberid = " + g1Var.f166478x.f166838s + " enable data accept " + g1Var.f166478x.f166843t1 + " rudp accept th" + g1Var.f166478x.f166849v1);
            bq6 bq6Var = jo6Var.f402592g;
            int i27 = bq6Var.f395848x;
            if (i27 > 0) {
                bq6Var.f395848x = i27 - 1;
                nd4.d0.c(str3, "zhengxue[ENCRYPT] got encryptStrategy[" + bq6Var.f395848x + "] from ackresp relaydata");
            } else {
                bq6Var.f395848x = 1;
                nd4.d0.c(str3, "zhengxue[LOGIC]:got no EncryptStrategy in ackresp mrdata");
            }
            nd4.d0.c(str3, "ack with switchtcpcnt  =" + g1Var.f166478x.D + " RedirectReqThreshold =" + bq6Var.E + " BothSideSwitchFlag =" + bq6Var.F + " WifiScanInterval =" + jo6Var.f402597o);
            v2protocal v2protocalVar2 = g1Var.f166478x;
            v2protocalVar2.f166816k1 = bq6Var.F;
            nh5 nh5Var2 = bq6Var.H;
            if (nh5Var2 != null && (gVar3 = nh5Var2.f405660f) != null) {
                v2protocalVar2.G = gVar3.g();
            }
            nh5 nh5Var3 = jo6Var.f402600r;
            if (nh5Var3 != null && (gVar2 = nh5Var3.f405660f) != null) {
                g1Var.f166478x.H = gVar2.g();
            }
            int i28 = bq6Var.f395833f;
            v2protocal v2protocalVar3 = g1Var.f166478x;
            v2protocalVar3.Q1.f166670g = (byte) 1;
            v2protocalVar3.A = i28;
            g1Var.N(bq6Var.f395831d.f400976e.f405660f.g());
            g1Var.B();
            nh5 nh5Var4 = bq6Var.f395840p;
            if (nh5Var4 != null && (gVar = nh5Var4.f405660f) != null && (nh5Var = bq6Var.C) != null && nh5Var.f405660f != null) {
                byte[] bArrG = gVar.g();
                int i29 = bq6Var.f395839o;
                int i36 = bq6Var.f395848x;
                byte[] bArrG2 = bq6Var.C.f405660f.g();
                v2protocal v2protocalVar4 = g1Var.f166478x;
                v2protocalVar4.f166856y = i29;
                v2protocalVar4.f166859z = bArrG;
                v2protocalVar4.f166807h1 = i36;
                v2protocalVar4.f166810i1 = bArrG2;
            }
            int i37 = bq6Var.f395843s;
            int i38 = bq6Var.f395844t;
            int i39 = bq6Var.f395845u;
            int i46 = bq6Var.f395846v;
            int i47 = bq6Var.f395847w;
            v2protocal v2protocalVar5 = g1Var.f166478x;
            v2protocalVar5.X0 = i37;
            v2protocalVar5.Y0 = i38;
            v2protocalVar5.Z0 = i39;
            v2protocalVar5.f166785a1 = i46;
            v2protocalVar5.f166789b1 = i47;
            g1Var.M(bq6Var.f395832e.f400976e.f405660f.g());
            j1.e().j(new a(this, bq6Var));
        }
    }
}
