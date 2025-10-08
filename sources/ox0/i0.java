package ox0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import tq4.ci;
import wq4.b20;
import wq4.c20;
import wq4.nh5;
import wq4.np4;
import wq4.op4;

/* loaded from: classes4.dex */
public class i0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f322891d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f322892e;

    public i0(int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new np4();
        lVar.f66575b = new op4();
        lVar.f66576c = "/cgi-bin/micromsg-bin/openimsync";
        lVar.f66577d = 810;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f322892e = oVarA;
        ((np4) oVarA.f66620a.f66594a).f405904d = i16;
        m2.j("MicroMsg.Openim.NetsceneOpenIMSync", "opim sync init:%d", Integer.valueOf(hashCode()));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        byte[] bArrA = dv0.e2.f216291a.a();
        nh5 nh5Var = new nh5();
        nh5Var.d(bArrA);
        com.tencent.mm.modelbase.o oVar = this.f322892e;
        ((np4) oVar.f66620a.f66594a).f405905e = nh5Var;
        this.f322891d = u0Var;
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 810;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.Openim.NetsceneOpenIMSync", "netId :%d errType: %d, errCode: %d, errMsg:%s, hashcode:%d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str, Integer.valueOf(hashCode()));
        if (i17 != 0 || i18 != 0) {
            this.f322891d.onSceneEnd(i17, i18, str, this);
            return;
        }
        com.tencent.mm.modelbase.o oVar = this.f322892e;
        np4 np4Var = (np4) oVar.f66620a.f66594a;
        op4 op4Var = (op4) oVar.f66621b.f66604a;
        c20 c20Var = op4Var.f406714d;
        if (c20Var != null && c20Var.f396095e.size() > 0) {
            m2.j("MicroMsg.Openim.NetsceneOpenIMSync", "onGYNetEnd, cmd size:%d", Integer.valueOf(op4Var.f406714d.f396095e.size()));
            Iterator it = op4Var.f406714d.f396095e.iterator();
            while (it.hasNext()) {
                ((n60.k) ((o60.b0) bv4.n0.c(o60.b0.class))).fa((b20) it.next());
            }
        }
        nh5 nh5Var = op4Var.f406716f;
        if (nh5Var != null) {
            byte[] bArrG = nh5Var.f405660f.g();
            dv0.d2 d2Var = dv0.e2.f216291a;
            byte[] bArrC = ci.c(d2Var.a(), bArrG);
            if (bArrC != null && bArrC.length > 0) {
                d2Var.d(bArrC, true);
            }
        }
        if ((op4Var.f406715e & np4Var.f405904d) != 0) {
            doScene(dispatcher(), this.f322891d);
        } else {
            m2.j("MicroMsg.Openim.NetsceneOpenIMSync", "onGYNetEnd end", null);
            this.f322891d.onSceneEnd(0, 0, "", this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 20;
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.modelbase.p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        return com.tencent.mm.modelbase.p1.EOk;
    }

    @Override // com.tencent.mm.modelbase.n1
    public boolean uniqueInNetsceneQueue() {
        return true;
    }
}
