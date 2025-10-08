package g32;

import wq4.kd;
import wq4.oh5;
import wq4.yj2;
import wq4.zj2;

/* loaded from: classes2.dex */
public final class k2 extends qp2.j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(int i16, String authToken, String username) {
        super(null, null, 2, null);
        kotlin.jvm.internal.o.g(authToken, "authToken");
        kotlin.jvm.internal.o.g(username, "username");
        yj2 yj2Var = new yj2();
        yj2Var.set(1, Integer.valueOf(i16));
        yj2Var.set(2, authToken);
        yj2Var.set(3, username);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = yj2Var;
        zj2 zj2Var = new zj2();
        zj2Var.set(0, new kd());
        kd kdVar = (kd) zj2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = zj2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderrealnameverify";
        lVar.f66577d = 9950;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderRealName", "init opType:" + i16 + ", authToken:" + authToken + " username:" + username, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        zj2 resp = (zj2) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderRealName", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str, null);
    }
}
