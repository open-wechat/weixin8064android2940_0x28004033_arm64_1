package dv0;

import com.tencent.mm.sdk.platformtools.x8;
import wq4.uy4;
import wq4.vy4;
import wq4.wc6;

/* loaded from: classes4.dex */
public class q0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f216403d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f216404e;

    public q0(int i16, String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new uy4();
        lVar.f66575b = new vy4();
        lVar.f66576c = "/cgi-bin/micromsg-bin/postinvitefriendsmsg";
        lVar.f66577d = 1804;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f216404e = oVarA;
        uy4 uy4Var = (uy4) oVarA.f66620a.f66594a;
        uy4Var.f412093d = i16;
        uy4Var.f412095f = str;
        if ((i16 & 16) > 0) {
            h45.j jVar = new h45.j();
            wc6 wc6Var = new wc6();
            nn5.i iVar = jVar.f259081b;
            if (iVar == null) {
                wc6Var = null;
            } else if (!x8.K0(iVar.f312929d)) {
                nn5.i iVar2 = jVar.f259081b;
                wc6Var.f413292d = iVar2.f312929d;
                wc6Var.f413293e = iVar2.f312930e;
            }
            uy4Var.f412096g = wc6Var;
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f216403d = u0Var;
        return dispatch(sVar, this.f216404e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1804;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        if (i17 == 0 && i18 == 0) {
            this.f216403d.onSceneEnd(i17, i18, str, this);
        } else {
            this.f216403d.onSceneEnd(i17, i18, str, this);
        }
    }
}
