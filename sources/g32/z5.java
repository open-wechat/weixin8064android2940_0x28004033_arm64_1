package g32;

import wq4.eg2;
import wq4.fg2;
import wq4.kd;

/* loaded from: classes2.dex */
public final class z5 extends qp2.u {

    /* renamed from: g, reason: collision with root package name */
    public final String f235840g;

    /* renamed from: h, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f235841h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f235842i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5(int i16, String reportData) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(reportData, "reportData");
        this.f235840g = "Finder.NetSceneFinderPassReport";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 4093;
        eg2 eg2Var = new eg2();
        eg2Var.set(1, Integer.valueOf(i16));
        eg2Var.set(2, reportData);
        lVar.f66574a = eg2Var;
        fg2 fg2Var = new fg2();
        fg2Var.set(0, new kd());
        lVar.f66575b = fg2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderpassreport";
        this.f235841h = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderPassReport", "NetSceneFinderPassReport " + i16 + ", " + reportData, null);
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f235840g, "NetSceneFinderPassReport onGYNetEnd " + i17 + ' ' + i18 + ' ' + str + ' ', null);
        com.tencent.mm.modelbase.u0 u0Var = this.f235842i;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235842i = u0Var;
        com.tencent.mm.sdk.platformtools.m2.j(this.f235840g, "NetSceneFinderPassReport doScene", null);
        return dispatch(sVar, this.f235841h, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4093;
    }
}
