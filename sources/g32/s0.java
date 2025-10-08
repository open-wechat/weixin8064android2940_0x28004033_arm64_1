package g32;

import wq4.kd;
import wq4.oh5;
import wq4.x11;
import wq4.y11;

/* loaded from: classes.dex */
public final class s0 extends qp2.j {

    /* renamed from: t */
    public final String f235697t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(String finderUsername) {
        super(null, null, 3, null);
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        this.f235697t = "MicroMsg.CgiFinderGetLiveIncomePage";
        x11 x11Var = new x11();
        x11Var.set(1, i4.f235504a.a(6477));
        x11Var.set(2, finderUsername);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = x11Var;
        y11 y11Var = new y11();
        y11Var.set(0, new kd());
        kd kdVar = (kd) y11Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = y11Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetliveincomepage";
        lVar.f66577d = 6477;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CgiFinderGetLiveIncomePage", "init " + x11Var.getString(2), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        y11 resp = (y11) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f235697t, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }
}
