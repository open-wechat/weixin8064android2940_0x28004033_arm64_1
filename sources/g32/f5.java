package g32;

import wq4.al2;
import wq4.f01;
import wq4.g01;

/* loaded from: classes2.dex */
public final class f5 extends qp2.u {

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f235453g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f235454h;

    /* renamed from: i, reason: collision with root package name */
    public final int f235455i;

    public f5(String str, com.tencent.mm.protobuf.g gVar, int i16, al2 al2Var) {
        super(al2Var);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 5801;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetdraft";
        f01 f01Var = new f01();
        f01Var.set(2, str);
        f01Var.set(3, 0);
        f01Var.set(4, gVar);
        f01Var.set(1, i4.f235504a.b(5801, al2Var));
        lVar.f66574a = f01Var;
        lVar.f66575b = new g01();
        this.f235453g = lVar.a();
        this.f235455i = i16;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderGetDraft", "NetSceneFinderGetDraft init finderUserName " + str + " lastBuffer:" + gVar, null);
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderGetDraft", "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.protobuf.f fVar = this.f235453g.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetDraftResponse");
            ((g01) fVar).getList(1);
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f235454h;
        if (u0Var != null) {
            kotlin.jvm.internal.o.d(u0Var);
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235454h = u0Var;
        return dispatch(sVar, this.f235453g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5801;
    }
}
