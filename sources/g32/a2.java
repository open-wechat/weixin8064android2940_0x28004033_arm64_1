package g32;

import wq4.kd;
import wq4.oh5;
import wq4.rx0;
import wq4.sx0;

/* loaded from: classes.dex */
public final class a2 extends qp2.j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(String username) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(username, "username");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        rx0 rx0Var = new rx0();
        rx0Var.set(2, username);
        lVar.f66574a = rx0Var;
        sx0 sx0Var = new sx0();
        sx0Var.set(0, new kd());
        kd kdVar = (kd) sx0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = sx0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderfetchmyredpacketcover";
        lVar.f66577d = 8946;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderMyRedPackCover", "[init] username:" + rx0Var.getString(2), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        sx0 resp = (sx0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderMyRedPackCover", "[onCgiEnd] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }
}
