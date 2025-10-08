package bu0;

import wq4.ep5;
import wq4.fp5;
import wq4.yi;

/* loaded from: classes4.dex */
public class v2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f17961d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f17962e;

    /* renamed from: f */
    public Object f17963f;

    public v2(yi yiVar, int i16, int i17, Object obj) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ep5();
        lVar.f66575b = new fp5();
        lVar.f66576c = "/cgi-bin/mmocbiz-bin/setbizenterpriseattr";
        lVar.f66577d = 1228;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f17962e = oVarA;
        ep5 ep5Var = (ep5) oVarA.f66620a.f66594a;
        ep5Var.f398368f = yiVar;
        ep5Var.f398367e = i16;
        ep5Var.f398366d = i17;
        this.f17963f = obj;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f17961d = u0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSetBizEnterpriseAttr", "do scene", null);
        return dispatch(sVar, this.f17962e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1228;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.modelbase.u0 u0Var = this.f17961d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
