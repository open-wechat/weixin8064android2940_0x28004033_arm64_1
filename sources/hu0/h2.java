package hu0;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.ew5;
import wq4.fw5;

/* loaded from: classes4.dex */
public class h2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f264956d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f264957e;

    public h2(int i16, int i17, int i18) {
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(i17);
        Integer numValueOf3 = Integer.valueOf(i18);
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetCdnDistance", "summersafecdn init Scene ver %d prov %d city %d [%s]", numValueOf, numValueOf2, numValueOf3, new c4());
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ew5();
        lVar.f66575b = new fw5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmsnsgetcdndistance";
        lVar.f66577d = 7989;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f264956d = oVarA;
        ew5 ew5Var = (ew5) oVarA.f66620a.f66594a;
        ew5Var.f398558d = i16;
        ew5Var.f398560f = i17;
        ew5Var.f398559e = i18;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f264957e = u0Var;
        if (rg0.j1.b().h() != 0) {
            return dispatch(sVar, this.f264956d, this);
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneGetCdnDistance", "has not set uin.", null);
        return -1;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 7989;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.protobuf.g gVar;
        fw5 fw5Var = (fw5) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        if (i17 == 0 && i18 == 0 && (gVar = fw5Var.f399451d) != null) {
            try {
                CdnLogic.setSnsDistanceData(fw5Var.f399452e, fw5Var.f399454g, fw5Var.f399453f, gVar.g());
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneGetCdnDistance", "what: %s", e16.getLocalizedMessage());
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneGetCdnDistance", e16, "", new Object[0]);
            }
            this.f264957e.onSceneEnd(i17, i18, str, this);
            return;
        }
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(i17);
        objArr[1] = Integer.valueOf(i18);
        objArr[2] = Boolean.valueOf(fw5Var.f399451d == null);
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneGetCdnDistance", "onGYNetEnd: [%d ,%d]  data is null :%b", objArr);
        this.f264957e.onSceneEnd(i17, i18, str, this);
    }
}
