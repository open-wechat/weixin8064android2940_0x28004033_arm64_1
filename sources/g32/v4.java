package g32;

import java.util.LinkedList;
import wq4.cd2;
import wq4.kd;
import wq4.rq0;
import wq4.to0;
import wq4.uo0;

/* loaded from: classes.dex */
public final class v4 extends qp2.u {

    /* renamed from: g, reason: collision with root package name */
    public final String f235756g;

    /* renamed from: h, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f235757h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f235758i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4(long j16, int i16, String reportData, String bypassData) {
        LinkedList list;
        cd2 cd2Var;
        String string;
        super(null, 1, null);
        kotlin.jvm.internal.o.g(reportData, "reportData");
        kotlin.jvm.internal.o.g(bypassData, "bypassData");
        this.f235756g = "Finder.NetSceneFinderAdCommentReport";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 8083;
        to0 to0Var = new to0();
        to0Var.set(2, reportData);
        to0Var.set(3, bypassData);
        i4 i4Var = i4.f235504a;
        to0Var.set(1, i4Var.a(8083));
        i4Var.h((rq0) to0Var.getCustom(1), ph5.b0.c(new oh5.l(Integer.valueOf(i16), Long.valueOf(j16))), null);
        lVar.f66574a = to0Var;
        uo0 uo0Var = new uo0();
        uo0Var.set(0, new kd());
        lVar.f66575b = uo0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderadcommentreport";
        this.f235757h = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderAdCommentReport", "NetSceneFinderAdCommentReport  ".concat(reportData), null);
        rq0 rq0Var = (rq0) to0Var.getCustom(1);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderAdCommentReport", "NetSceneFinderAdCommentReport sessionBuffer: ".concat((rq0Var == null || (list = rq0Var.getList(7)) == null || (cd2Var = (cd2) ph5.n0.X(list)) == null || (string = cd2Var.getString(1)) == null) ? "" : string), null);
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f235756g, "NetSceneFinderCommentAdReport onGYNetEnd " + i17 + ' ' + i18 + ' ' + str + ' ', null);
        com.tencent.mm.modelbase.u0 u0Var = this.f235758i;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235758i = u0Var;
        com.tencent.mm.sdk.platformtools.m2.j(this.f235756g, "NetSceneFinderAdCommentReport doScene", null);
        return dispatch(sVar, this.f235757h, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 8083;
    }
}
