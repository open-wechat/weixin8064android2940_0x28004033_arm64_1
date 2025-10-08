package ed4;

import bv4.n0;
import com.tencent.mm.modelbase.u0;
import java.util.LinkedList;
import java.util.List;
import nd4.p0;
import nt0.w1;
import wq4.hq6;
import wq4.kp6;
import wq4.nh5;
import wq4.oh5;
import wq4.tp6;
import wq4.up6;

/* loaded from: classes13.dex */
public class q extends e0 {
    public q(List list, byte[] bArr, byte[] bArr2, int i16, int i17, int i18, int i19, LinkedList linkedList, long j16, long j17) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new tp6();
        lVar.f66575b = new up6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/voipinvite";
        lVar.f66577d = 170;
        lVar.f66578e = 63;
        lVar.f66579f = 1000000063;
        this.f220545d = lVar.a();
        int iSa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_voipinvite_retry_count, 0);
        if (iSa == 0) {
            this.f220545d.setIsUserCmd(true);
        }
        tp6 tp6Var = (tp6) this.f220545d.f66620a.f66594a;
        LinkedList linkedList2 = new LinkedList();
        for (int i26 = 0; i26 < list.size(); i26++) {
            oh5 oh5Var = new oh5();
            oh5Var.f406577d = (String) list.get(i26);
            oh5Var.f406578e = true;
            linkedList2.add(oh5Var);
        }
        tp6Var.f410927d = w1.s();
        tp6Var.f410929f = linkedList2;
        tp6Var.f410928e = linkedList2.size();
        tp6Var.f410932i = i16;
        tp6Var.f410933m = i17;
        tp6Var.f410936p = i18;
        tp6Var.f410939s = i19;
        hq6 hq6Var = new hq6();
        hq6Var.f400975d = 2;
        nh5 nh5Var = new nh5();
        nh5Var.d(bArr);
        hq6Var.f400976e = nh5Var;
        tp6Var.f410930g = hq6Var;
        hq6 hq6Var2 = new hq6();
        hq6Var2.f400975d = 3;
        nh5 nh5Var2 = new nh5();
        nh5Var2.d(bArr2);
        hq6Var2.f400976e = nh5Var2;
        tp6Var.f410931h = hq6Var2;
        tp6Var.f410937q = System.currentTimeMillis();
        tp6Var.f410943w = this.f220548g.f166478x.getIpStack();
        int iDa = ((d63.n) ((c63.f) n0.c(c63.f.class))).da(2);
        nd4.d0.c("MicroMsg.NetSceneVoipInvite", "simType:" + iDa + " ipstack:" + tp6Var.f410943w + " retry count:" + iSa);
        if (iDa == 0) {
            tp6Var.f410940t = 0;
        } else if (iDa == 3) {
            tp6Var.f410940t = 3;
        } else {
            tp6Var.f410940t = iDa != 1 ? 2 : 1;
        }
        tp6Var.f410941u = linkedList.size();
        tp6Var.f410942v = linkedList;
        kp6 kp6VarC = p0.c();
        tp6Var.f410944x = kp6VarC;
        kp6VarC.f403342n = j16;
        kp6VarC.f403343o = j17;
    }

    @Override // ed4.e0
    public u0 M() {
        return new p(this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 170;
    }
}
