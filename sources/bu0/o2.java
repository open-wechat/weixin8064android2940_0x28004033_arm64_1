package bu0;

import java.util.Date;
import tq4.lf;
import wq4.q35;
import wq4.r35;

/* loaded from: classes10.dex */
public class o2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f17908d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f17909e;

    /* renamed from: f */
    public final Object f17910f;

    public o2(m mVar, int i16, int i17, int i18, int i19, Object obj) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new q35();
        lVar.f66575b = new r35();
        lVar.f66576c = "/cgi-bin/mmocbiz-bin/reportpluginstat";
        lVar.f66577d = 2805;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f17909e = oVarA;
        q35 q35Var = (q35) oVarA.f66620a.f66594a;
        q35Var.f407978d = i16;
        q35Var.f407979e = mVar.field_wwCorpId;
        q35Var.f407981g = mVar.field_wwUserVid;
        q35Var.f407982h = rg0.j1.b().h();
        q35Var.f407983i = i18;
        q35Var.f407984m = i17;
        q35Var.f407985n = i19;
        q35Var.f407986o = new Date().getTime();
        q35Var.f407987p = 1;
        q35Var.f407988q = com.tencent.mm.sdk.platformtools.a0.a(null, lf.f366626g);
        this.f17910f = obj;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f17908d = u0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneEnterprisePushStat", "do scene", null);
        return dispatch(sVar, this.f17909e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2805;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.modelbase.u0 u0Var = this.f17908d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
