package ox0;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.ya3;
import wq4.za3;

/* loaded from: classes2.dex */
public class a0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f322819d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f322820e;

    public a0(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ya3();
        lVar.f66575b = new za3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getopenurl";
        lVar.f66577d = 913;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f322820e = oVarA;
        m2.j("MicroMsg.NetSceneGetOpenIMUrl", "NetSceneGetOpenIMUrl username: %s", str);
        ((ya3) oVarA.f66620a.f66594a).f415047d = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f322819d = u0Var;
        return dispatch(sVar, this.f322820e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 913;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneGetOpenIMUrl", "onGYNetEnd : errType : %d, errCode : %d, errMsg : %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 != 0 || i18 != 0) {
            this.f322819d.onSceneEnd(i17, i18, str, this);
        } else {
            m2.j("MicroMsg.NetSceneGetOpenIMUrl", "openUrl %s", ((za3) this.f322820e.f66621b.f66604a).f415890d);
            this.f322819d.onSceneEnd(i17, i18, str, this);
        }
    }
}
