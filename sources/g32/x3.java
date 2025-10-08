package g32;

import wq4.kd;
import wq4.oh5;
import wq4.p01;
import wq4.q01;

/* loaded from: classes2.dex */
public final class x3 extends com.tencent.mm.modelbase.i {
    public x3(String finderUserName, int i16, com.tencent.mm.protobuf.g gVar, long j16, int i17) {
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        p01 p01Var = new p01();
        p01Var.f406934e = finderUserName;
        p01Var.f406935f = i16;
        p01Var.f406937h = j16;
        p01Var.f406936g = gVar;
        p01Var.f406938i = i17;
        p01Var.f406933d = i4.f235504a.a(3871);
        lVar.f66574a = p01Var;
        q01 q01Var = new q01();
        q01Var.setBaseResponse(new kd());
        kd baseResponse = q01Var.getBaseResponse();
        if (baseResponse != null) {
            baseResponse.f403045e = new oh5();
        }
        lVar.f66575b = q01Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetfeedfavlist ";
        lVar.f66577d = 3871;
        k(lVar.a());
        StringBuilder sb6 = new StringBuilder("CgiGetFinderFeedLikedList init finderUsername=");
        sb6.append(finderUserName);
        sb6.append(" scene=");
        sb6.append(i16);
        sb6.append(" lastBuffer=");
        sb6.append(gVar != null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiGetFinderFeedLikedList", sb6.toString(), null);
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiGetFinderFeedLikedList", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " resp=" + ((q01) fVar) + " thread=" + Thread.currentThread(), null);
    }
}
