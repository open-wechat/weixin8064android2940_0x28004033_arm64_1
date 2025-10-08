package bu0;

import wq4.pt3;
import wq4.qt3;

/* loaded from: classes2.dex */
public class s2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f17938d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f17939e;

    /* renamed from: f, reason: collision with root package name */
    public final String f17940f;

    public s2(String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new pt3();
        lVar.f66575b = new qt3();
        lVar.f66576c = "/cgi-bin/mmkf-bin/kfgetbindlist";
        lVar.f66577d = 674;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f17939e = oVarA;
        pt3 pt3Var = (pt3) oVarA.f66620a.f66594a;
        pt3Var.f407631d = str;
        pt3Var.f407632e = str2;
        this.f17940f = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f17938d = u0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneKFGetBindList", "do scene", null);
        return dispatch(sVar, this.f17939e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 674;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneKFGetBindList", "onGYNetEnd code(%d, %d)", Integer.valueOf(i17), Integer.valueOf(i18));
        com.tencent.mm.modelbase.u0 u0Var = this.f17938d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
