package ed4;

import bv4.n0;
import com.tencent.mm.modelbase.u0;
import java.util.LinkedList;
import nd4.p0;
import wq4.hq6;
import wq4.io6;
import wq4.jo6;
import wq4.nh5;

/* loaded from: classes13.dex */
public class c extends e0 {

    /* renamed from: h */
    public final String f220537h = "MicroMsg.NetSceneVoipAck";

    public c(int i16, long j16, int i17, byte[] bArr, byte[] bArr2, String str, LinkedList linkedList) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new io6();
        lVar.f66575b = new jo6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/voipack";
        lVar.f66577d = 305;
        lVar.f66578e = 123;
        lVar.f66579f = 1000000123;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f220545d = oVarA;
        io6 io6Var = (io6) oVarA.f66620a.f66594a;
        io6Var.f401777d = i16;
        io6Var.f401778e = j16;
        io6Var.f401785o = i17;
        if (i17 != 1) {
            io6Var.f401780g = 0;
            return;
        }
        io6Var.f401784n = str;
        hq6 hq6Var = new hq6();
        hq6Var.f400975d = 2;
        nh5 nh5Var = new nh5();
        nh5Var.d(bArr);
        hq6Var.f400976e = nh5Var;
        io6Var.f401781h = hq6Var;
        hq6 hq6Var2 = new hq6();
        hq6Var2.f400975d = 3;
        nh5 nh5Var2 = new nh5();
        nh5Var2.d(bArr2);
        hq6Var2.f400976e = nh5Var2;
        io6Var.f401782i = hq6Var2;
        io6Var.f401786p = System.currentTimeMillis();
        io6Var.f401790t = this.f220548g.f166478x.getIpStack();
        io6Var.f401780g = 1;
        int iDa = ((d63.n) ((c63.f) n0.c(c63.f.class))).da(2);
        nd4.d0.c("MicroMsg.NetSceneVoipAck", "simType:" + iDa + " ipstack:" + io6Var.f401790t);
        if (iDa == 0) {
            io6Var.f401787q = 0;
        } else if (iDa == 3) {
            io6Var.f401787q = 3;
        } else {
            io6Var.f401787q = iDa != 1 ? 2 : 1;
        }
        io6Var.f401788r = linkedList.size();
        io6Var.f401789s = linkedList;
        io6Var.f401791u = p0.c();
    }

    @Override // ed4.e0
    public u0 M() {
        return new b(this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 305;
    }
}
