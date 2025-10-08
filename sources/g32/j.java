package g32;

import wq4.ko0;
import wq4.lo0;

/* loaded from: classes2.dex */
public final class j extends com.tencent.mm.modelbase.i {

    /* renamed from: m, reason: collision with root package name */
    public final String f235516m;

    public j(String finderUsername, com.tencent.mm.protobuf.g gVar, int i16) {
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        String strConcat = "Cgi.FinderAccountRecommend#".concat(finderUsername);
        this.f235516m = strConcat;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        ko0 ko0Var = new ko0();
        ko0Var.set(1, i4.f235504a.a(10027));
        ko0Var.set(2, finderUsername);
        ko0Var.set(4, gVar);
        ko0Var.set(5, Integer.valueOf(i16));
        lVar.f66574a = ko0Var;
        lVar.f66575b = new lo0();
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderacctrecommend";
        lVar.f66577d = 10027;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j(strConcat, "[CgiFinderAccountRecommend] created...", null);
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        lo0 resp = (lo0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f235516m, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str, null);
    }

    @Override // com.tencent.mm.modelbase.i
    public ma5.g j() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f235516m, "[run]...", null);
        ma5.g gVarJ = super.j();
        kotlin.jvm.internal.o.f(gVarJ, "run(...)");
        return gVarJ;
    }
}
