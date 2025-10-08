package gm1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.o06;

/* loaded from: classes11.dex */
public class w extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f254539d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f254540e;

    /* renamed from: f */
    public String f254541f;

    /* renamed from: g */
    public int f254542g;

    /* renamed from: h */
    public String f254543h;

    public w(String str, int i16, String str2, String str3, String str4, String str5, int i17, int i18, o06 o06Var) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new wq4.s0();
        lVar.f66575b = new wq4.t0();
        lVar.f66576c = "/cgi-bin/micromsg-bin/acceptcarditem";
        lVar.f66577d = 1037;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f254539d = oVarA;
        wq4.s0 s0Var = (wq4.s0) oVarA.f66620a.f66594a;
        s0Var.f409479f = str;
        s0Var.f409477d = str2;
        s0Var.f409478e = i16;
        s0Var.f409480g = str3;
        s0Var.f409482i = str4;
        s0Var.f409481h = str5;
        s0Var.f409483m = i17;
        s0Var.f409484n = i18;
        s0Var.f409485o = o06Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f254540e = u0Var;
        return dispatch(sVar, this.f254539d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1037;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneAcceptCardItem", "onGYNetEnd, errType = " + i17 + " errCode = " + i18, null);
        com.tencent.mm.modelbase.o oVar = this.f254539d;
        if (i17 == 0 && i18 == 0) {
            wq4.t0 t0Var = (wq4.t0) oVar.f66621b.f66604a;
            if (t0Var != null) {
                this.f254541f = t0Var.f410356d;
                this.f254542g = t0Var.f410357e;
                this.f254543h = t0Var.f410358f;
            }
        } else {
            wq4.t0 t0Var2 = (wq4.t0) oVar.f66621b.f66604a;
            if (t0Var2 != null) {
                this.f254541f = t0Var2.f410356d;
                this.f254542g = t0Var2.f410357e;
                this.f254543h = t0Var2.f410358f;
            }
        }
        this.f254540e.onSceneEnd(i17, i18, str, this);
    }
}
