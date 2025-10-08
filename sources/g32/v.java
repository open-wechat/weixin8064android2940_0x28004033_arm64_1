package g32;

import wq4.al2;
import wq4.av0;
import wq4.kd;
import wq4.oh5;
import wq4.rq0;
import wq4.rv1;
import wq4.zu0;

/* loaded from: classes.dex */
public final class v extends qp2.j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(String userName, rv1 noticeInfo, int i16, al2 al2Var) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(noticeInfo, "noticeInfo");
        zu0 zu0Var = new zu0();
        zu0Var.set(2, userName);
        zu0Var.set(3, noticeInfo);
        zu0Var.set(4, Integer.valueOf(i16));
        zu0Var.set(1, i4.f235504a.b(6653, al2Var));
        rq0 rq0Var = (rq0) zu0Var.getCustom(1);
        if (rq0Var != null) {
            rq0Var.set(1, Integer.valueOf(al2Var != null ? al2Var.getInteger(7) : 0));
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = zu0Var;
        av0 av0Var = new av0();
        av0Var.set(0, new kd());
        kd kdVar = (kd) av0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = av0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findercreatelivenotice";
        lVar.f66577d = 6653;
        k(lVar.a());
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        av0 resp = (av0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("Cgi.CgiFinderCreateLiveNotice", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }
}
