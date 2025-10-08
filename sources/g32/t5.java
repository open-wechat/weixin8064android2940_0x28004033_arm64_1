package g32;

import wq4.al2;
import wq4.fz0;
import wq4.gz0;
import wq4.rq0;

/* loaded from: classes2.dex */
public final class t5 extends qp2.u {

    /* renamed from: g, reason: collision with root package name */
    public int f235729g;

    /* renamed from: h, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f235730h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f235731i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t5(long j16, int i16, String finderUsername, String ecSource, com.tencent.mm.protobuf.g gVar, al2 al2Var) {
        super(al2Var);
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        kotlin.jvm.internal.o.g(ecSource, "ecSource");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 5244;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetallwindowproducts";
        fz0 fz0Var = new fz0();
        fz0Var.set(2, finderUsername);
        fz0Var.set(3, gVar);
        i4 i4Var = i4.f235504a;
        fz0Var.set(1, i4Var.b(5244, al2Var));
        i4Var.h((rq0) fz0Var.getCustom(1), ph5.b0.c(new oh5.l(Integer.valueOf(al2Var != null ? al2Var.getInteger(7) : 0), Long.valueOf(j16))), null);
        lf0.g gVar2 = new lf0.g();
        gVar2.o("from_commentscene", i16);
        gVar2.h("from_feedid", ah0.v.t(j16));
        String string = gVar2.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        lVar.f66574a = fz0Var;
        fz0Var.set(4, string);
        fz0Var.set(5, ecSource);
        lVar.f66575b = new gz0();
        this.f235730h = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("NetSceneFinderGetWindowProducts", "init finderUserName=" + finderUsername + ", ec_source:" + ecSource + ", entranceReportInfo=" + string, null);
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("NetSceneFinderGetWindowProducts", "onCgiEnd: errType=" + i17 + ", errCode=" + i18 + ", errMsg=" + str, null);
        com.tencent.mm.modelbase.u0 u0Var = this.f235731i;
        if (u0Var != null) {
            kotlin.jvm.internal.o.d(u0Var);
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235731i = u0Var;
        return dispatch(sVar, this.f235730h, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5244;
    }
}
