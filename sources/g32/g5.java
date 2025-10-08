package g32;

import java.util.LinkedList;
import pp2.bb;
import wq4.al2;
import wq4.j01;
import wq4.k01;

/* loaded from: classes.dex */
public final class g5 extends qp2.u implements bb {

    /* renamed from: g */
    public final com.tencent.mm.modelbase.o f235466g;

    /* renamed from: h */
    public com.tencent.mm.modelbase.u0 f235467h;

    /* renamed from: i */
    public final String f235468i;

    public g5(com.tencent.mm.protobuf.g gVar, long j16, int i16, al2 al2Var) {
        super(null, 1, null);
        this.f235468i = "Finder.NetSceneFinderGetFansList";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 3531;
        j01 j01Var = new j01();
        j01Var.set(1, np2.c.f(al2Var));
        j01Var.set(3, gVar);
        j01Var.set(4, i4.f235504a.a(3531));
        j01Var.set(5, Long.valueOf(j16));
        j01Var.set(6, Integer.valueOf(i16));
        lVar.f66574a = j01Var;
        lVar.f66575b = new k01();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetfanslist";
        this.f235466g = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderGetFansList", "NetSceneFinderGetFansList,liveId:" + j16 + ",scene:" + i16, null);
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f235468i, "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        if (i17 == 0 && i18 == 0) {
            ql3.f.INSTANCE.idkeyStat(1279L, 9L, 1L, false);
        } else {
            ql3.f.INSTANCE.idkeyStat(1279L, 10L, 1L, false);
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f235467h;
        if (u0Var != null) {
            kotlin.jvm.internal.o.d(u0Var);
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    public LinkedList O() {
        com.tencent.mm.protobuf.f fVar = this.f235466g.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetFansListResponse");
        return ((k01) fVar).getList(5);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235467h = u0Var;
        return dispatch(sVar, this.f235466g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3531;
    }
}
