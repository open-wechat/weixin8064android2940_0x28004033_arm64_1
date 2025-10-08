package g32;

import java.util.LinkedList;
import wq4.cd2;
import wq4.fp0;
import wq4.gp0;
import wq4.kd;
import wq4.rq0;
import wq4.zc2;

/* loaded from: classes2.dex */
public final class y4 extends qp2.u {

    /* renamed from: g, reason: collision with root package name */
    public final String f235810g;

    /* renamed from: h, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f235811h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f235812i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y4(long j16, int i16, int i17, String reportData, zc2 zc2Var) {
        LinkedList list;
        cd2 cd2Var;
        String string;
        super(null, 1, null);
        kotlin.jvm.internal.o.g(reportData, "reportData");
        this.f235810g = "Finder.NetSceneFinderAdReport";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 9935;
        fp0 fp0Var = new fp0();
        fp0Var.set(2, Integer.valueOf(i17));
        fp0Var.set(3, reportData);
        i4 i4Var = i4.f235504a;
        fp0Var.set(1, i4Var.a(9935));
        fp0Var.set(5, zc2Var);
        i4Var.h((rq0) fp0Var.getCustom(1), ph5.b0.c(new oh5.l(Integer.valueOf(i16), Long.valueOf(j16))), null);
        lVar.f66574a = fp0Var;
        gp0 gp0Var = new gp0();
        gp0Var.set(0, new kd());
        lVar.f66575b = gp0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderadreport";
        this.f235811h = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderAdReport", "NetSceneFinderAdReport " + i17 + ", " + reportData, null);
        rq0 rq0Var = (rq0) fp0Var.getCustom(1);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderAdReport", "NetSceneFinderAdReport sessionBuffer: ".concat((rq0Var == null || (list = rq0Var.getList(7)) == null || (cd2Var = (cd2) ph5.n0.X(list)) == null || (string = cd2Var.getString(1)) == null) ? "" : string), null);
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f235810g, "NetSceneFinderAdReport onGYNetEnd " + i17 + ' ' + i18 + ' ' + str + ' ', null);
        com.tencent.mm.modelbase.u0 u0Var = this.f235812i;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235812i = u0Var;
        com.tencent.mm.sdk.platformtools.m2.j(this.f235810g, "NetSceneFinderAdReport doScene", null);
        return dispatch(sVar, this.f235811h, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 9935;
    }
}
