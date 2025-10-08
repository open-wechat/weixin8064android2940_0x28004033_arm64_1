package g32;

import wq4.al2;
import wq4.ap0;
import wq4.kd;
import wq4.oh5;
import wq4.zo0;

/* loaded from: classes2.dex */
public final class l extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final String f235540t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(String userName, String noticeId, al2 al2Var) {
        super(al2Var, null, 2, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(noticeId, "noticeId");
        this.f235540t = "Finder.CgiFinderAdLiveNotice";
        zo0 zo0Var = new zo0();
        zo0Var.set(2, userName);
        zo0Var.set(1, noticeId);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = zo0Var;
        ap0 ap0Var = new ap0();
        ap0Var.set(0, new kd());
        kd kdVar = (kd) ap0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = ap0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderadlivenotice";
        lVar.f66577d = 4164;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderAdLiveNotice", "init userName:" + userName + ", noticeId:" + noticeId, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        ap0 resp = (ap0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        String str2 = "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ';
        String str3 = this.f235540t;
        com.tencent.mm.sdk.platformtools.m2.j(str3, str2, null);
        if (i16 == 0 && i17 == 0 && resp.getInteger(2) > 0) {
            ((v52.j1) ((pp2.y6) bv4.n0.c(pp2.y6.class))).f378516d = resp.getInteger(2);
            com.tencent.mm.sdk.platformtools.m2.j(str3, "requestInterval " + resp.getInteger(2), null);
        }
    }
}
