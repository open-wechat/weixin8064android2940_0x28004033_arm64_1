package g32;

import wq4.al2;
import wq4.ol2;
import wq4.pl2;

/* loaded from: classes2.dex */
public final class a5 extends qp2.u {

    /* renamed from: g */
    public final String f235362g;

    /* renamed from: h */
    public final com.tencent.mm.modelbase.o f235363h;

    /* renamed from: i */
    public com.tencent.mm.modelbase.u0 f235364i;

    /* renamed from: m */
    public pl2 f235365m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5(String query, com.tencent.mm.protobuf.g gVar, al2 al2Var) {
        super(al2Var);
        kotlin.jvm.internal.o.g(query, "query");
        this.f235362g = "Finder.NetSceneFinderFansSearch";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 6665;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findersearchfans";
        ol2 ol2Var = new ol2();
        ol2Var.set(3, query);
        ol2Var.set(2, gVar);
        ol2Var.set(1, i4.f235504a.b(6665, al2Var));
        ol2Var.set(4, np2.c.f(al2Var));
        lVar.f66574a = ol2Var;
        lVar.f66575b = new pl2();
        this.f235363h = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderFansSearch", "NetSceneFinderFansSearch init query ".concat(query), null);
        this.f235365m = new pl2();
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f235362g, "errType %d, errCode %d, errMsg %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        com.tencent.mm.protobuf.f fVar = this.f235363h.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderSearchFansResponse");
        this.f235365m = (pl2) fVar;
        com.tencent.mm.modelbase.u0 u0Var = this.f235364i;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235364i = u0Var;
        return dispatch(sVar, this.f235363h, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6665;
    }
}
