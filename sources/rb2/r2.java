package rb2;

import g32.i4;
import java.util.LinkedList;
import wq4.p21;
import wq4.q21;

/* loaded from: classes2.dex */
public final class r2 extends qp2.u {

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f344045g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f344046h;

    public r2(long j16, long j17, String str, com.tencent.mm.protobuf.g gVar, int i16) {
        super(null, 1, null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 4168;
        p21 p21Var = new p21();
        p21Var.set(1, i4.f235504a.a(4168));
        p21Var.set(3, np2.c.f(this.f338769d));
        p21Var.set(2, Long.valueOf(j16));
        p21Var.set(4, Long.valueOf(j17));
        p21Var.set(6, gVar);
        p21Var.set(5, str);
        p21Var.set(7, Integer.valueOf(i16));
        lVar.f66574a = p21Var;
        lVar.f66575b = new q21();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetliverewardgains";
        this.f344045g = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderGetLiveReward", "NetSceneFinderGetLiveReward init, finderUsername = " + p21Var.getString(3) + ", liveId = " + j16 + ", objectId = " + j17 + ", objectNonceId = " + str + ",  lastBuffer = " + gVar + ", reward_type:" + i16, null);
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderGetLiveReward", "onGYNetEnd, errType:" + i17 + ", errCode:" + i18 + ", errMsg:" + str, null);
        com.tencent.mm.modelbase.u0 u0Var = this.f344046h;
        if (u0Var != null) {
            kotlin.jvm.internal.o.d(u0Var);
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    public final LinkedList O() {
        com.tencent.mm.protobuf.f fVar = this.f344045g.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetLiveRewardGainsResponse");
        LinkedList list = ((q21) fVar).getList(5);
        return list == null ? new LinkedList() : list;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f344046h = u0Var;
        return dispatch(sVar, this.f344045g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4168;
    }
}
