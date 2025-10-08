package bu0;

import wq4.g23;
import wq4.h23;

/* loaded from: classes4.dex */
public class p2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f17912d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f17913e;

    /* renamed from: f */
    public final Object f17914f;

    public p2(String str, int i16, Object obj) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new g23();
        lVar.f66575b = new h23();
        lVar.f66576c = "/cgi-bin/mmocbiz-bin/getbizenterpriseattr";
        lVar.f66577d = 1343;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f17913e = oVarA;
        g23 g23Var = (g23) oVarA.f66620a.f66594a;
        g23Var.f399573d = str;
        g23Var.f399574e = i16;
        g23Var.f399575f = com.tencent.mm.sdk.platformtools.k2.d().equals("zh_CN") ? 2 : 1;
        this.f17914f = obj;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f17912d = u0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetBizEnterpriseAttr", "do scene", null);
        return dispatch(sVar, this.f17913e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1343;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.modelbase.u0 u0Var = this.f17912d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
