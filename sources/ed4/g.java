package ed4;

import bv4.n0;
import com.tencent.mm.modelbase.u0;
import java.util.LinkedList;
import nd4.p0;
import wq4.hq6;
import wq4.mo6;
import wq4.nh5;
import wq4.no6;

/* loaded from: classes13.dex */
public class g extends e0 {

    /* renamed from: h */
    public final String f220550h = "MicroMsg.NetSceneVoipAnswer";

    public g(int i16, int i17, int i18, byte[] bArr, byte[] bArr2, long j16, boolean z16, boolean z17, LinkedList linkedList) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new mo6();
        lVar.f66575b = new no6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/voipanswer";
        lVar.f66577d = 172;
        lVar.f66578e = 65;
        lVar.f66579f = 1000000065;
        this.f220545d = lVar.a();
        int iSa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_voipanswer_retry_count, 1);
        if (iSa == 0) {
            this.f220545d.setIsUserCmd(true);
        }
        mo6 mo6Var = (mo6) this.f220545d.f66620a.f66594a;
        mo6Var.f405062f = i16;
        mo6Var.f405061e = i18;
        mo6Var.f405066m = i17;
        hq6 hq6Var = new hq6();
        hq6Var.f400975d = 2;
        nh5 nh5Var = new nh5();
        nh5Var.d(bArr);
        hq6Var.f400976e = nh5Var;
        mo6Var.f405063g = hq6Var;
        hq6 hq6Var2 = new hq6();
        hq6Var2.f400975d = 3;
        nh5 nh5Var2 = new nh5();
        nh5Var2.d(bArr2);
        hq6Var2.f400976e = nh5Var2;
        mo6Var.f405064h = hq6Var2;
        mo6Var.f405072s = this.f220548g.f166478x.getIpStack();
        mo6Var.f405065i = j16;
        if (z17) {
            mo6Var.f405068o = z16 ? 1 : 0;
        }
        mo6Var.f405067n = System.currentTimeMillis();
        int iDa = ((d63.n) ((c63.f) n0.c(c63.f.class))).da(2);
        nd4.d0.c("MicroMsg.NetSceneVoipAnswer", "simType:" + iDa + " ipstack:" + mo6Var.f405072s + " retry count:" + iSa);
        if (iDa == 0) {
            mo6Var.f405069p = 0;
        } else if (iDa == 3) {
            mo6Var.f405069p = 3;
        } else {
            mo6Var.f405069p = iDa != 1 ? 2 : 1;
        }
        if (linkedList != null) {
            mo6Var.f405070q = linkedList.size();
            mo6Var.f405071r = linkedList;
        }
        mo6Var.f405073t = p0.c();
    }

    @Override // ed4.e0
    public u0 M() {
        return new f(this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 172;
    }
}
