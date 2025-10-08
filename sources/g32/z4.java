package g32;

import java.util.LinkedList;
import wq4.lr0;
import wq4.mr0;

/* loaded from: classes2.dex */
public final class z4 extends qp2.u {

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f235838g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f235839h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4(String friendUsername, LinkedList bindList) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(friendUsername, "friendUsername");
        kotlin.jvm.internal.o.g(bindList, "bindList");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 4078;
        lr0 lr0Var = new lr0();
        lr0Var.set(1, i4.f235504a.a(4078));
        lr0Var.set(3, friendUsername);
        lr0Var.getList(2).addAll(bindList);
        oh5.l lVarC3 = ((to2.c0) d05.u.f207372a.e(dz0.w6.class).a(to2.c0.class)).C3();
        lr0Var.set(4, Float.valueOf(((Number) lVarC3.f319907d).floatValue()));
        lr0Var.set(5, Float.valueOf(((Number) lVarC3.f319908e).floatValue()));
        lVar.f66574a = lr0Var;
        lVar.f66575b = new mr0();
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderbindpoi";
        this.f235838g = lVar.a();
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderBindPoiStream", "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        com.tencent.mm.modelbase.u0 u0Var = this.f235839h;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    public final LinkedList O() {
        com.tencent.mm.protobuf.f fVar = this.f235838g.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderBindPoiResponse");
        return ((mr0) fVar).getList(1);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235839h = u0Var;
        return dispatch(sVar, this.f235838g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4078;
    }
}
