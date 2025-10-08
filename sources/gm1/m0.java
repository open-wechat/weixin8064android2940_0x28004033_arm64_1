package gm1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.pj3;
import wq4.qj3;

/* loaded from: classes4.dex */
public class m0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f254467d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f254468e;

    /* renamed from: f */
    public String f254469f;

    /* renamed from: g */
    public String f254470g;

    /* renamed from: h */
    public int f254471h;

    public m0(String str, String str2, int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new pj3();
        lVar.f66575b = new qj3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/giftcarditem";
        lVar.f66577d = 1045;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f254467d = oVarA;
        pj3 pj3Var = (pj3) oVarA.f66620a.f66594a;
        pj3Var.f407399d = str;
        pj3Var.f407400e = str2;
        pj3Var.f407401f = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f254468e = u0Var;
        return dispatch(sVar, this.f254467d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1045;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneGiftCardItem", "onGYNetEnd, errType = " + i17 + " errCode = " + i18, null);
        com.tencent.mm.modelbase.o oVar = this.f254467d;
        if (i17 == 0 && i18 == 0) {
            qj3 qj3Var = (qj3) oVar.f66621b.f66604a;
            if (qj3Var != null) {
                this.f254469f = qj3Var.f408329d;
                this.f254470g = qj3Var.f408331f;
                this.f254471h = qj3Var.f408330e;
            }
        } else {
            qj3 qj3Var2 = (qj3) oVar.f66621b.f66604a;
            if (qj3Var2 != null) {
                this.f254469f = qj3Var2.f408329d;
                this.f254470g = qj3Var2.f408331f;
                this.f254471h = qj3Var2.f408330e;
            }
        }
        this.f254468e.onSceneEnd(i17, i18, str, this);
    }
}
