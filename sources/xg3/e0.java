package xg3;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public class e0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f423429d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f423430e;

    public e0(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 3848;
        l0 l0Var = new l0();
        l0Var.f423482d = str;
        lVar.f66574a = l0Var;
        lVar.f66575b = new m0();
        lVar.f66576c = "/cgi-bin/micromsg-bin/preparebindxmail";
        m2.j("MicroMsg.NetScenePrepareBindXmail", "bindQQMail %s", str);
        this.f423429d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f423430e = u0Var;
        return dispatch(sVar, this.f423429d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3848;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        this.f423430e.onSceneEnd(i17, i18, str, this);
    }
}
