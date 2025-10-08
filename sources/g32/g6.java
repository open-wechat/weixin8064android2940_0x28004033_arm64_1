package g32;

import com.tencent.mars.cdn.CdnLogic;
import wq4.qj2;
import wq4.rj2;

/* loaded from: classes2.dex */
public final class g6 extends qp2.u {

    /* renamed from: g */
    public final String f235469g;

    /* renamed from: h */
    public final com.tencent.mm.modelbase.o f235470h;

    /* renamed from: i */
    public com.tencent.mm.modelbase.u0 f235471i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g6(String username) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(username, "username");
        this.f235469g = "Finder.NetSceneFinderQRCode";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        qj2 qj2Var = new qj2();
        qj2Var.set(1, username);
        qj2Var.set(2, i4.f235504a.a(CdnLogic.kAppTypeFestivalVideo));
        lVar.f66574a = qj2Var;
        lVar.f66575b = new rj2();
        lVar.f66577d = CdnLogic.kAppTypeFestivalVideo;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderqrcode";
        this.f235470h = lVar.a();
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f235469g, "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        com.tencent.mm.modelbase.u0 u0Var = this.f235471i;
        if (u0Var != null) {
            kotlin.jvm.internal.o.d(u0Var);
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235471i = u0Var;
        return dispatch(sVar, this.f235470h, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return CdnLogic.kAppTypeFestivalVideo;
    }
}
