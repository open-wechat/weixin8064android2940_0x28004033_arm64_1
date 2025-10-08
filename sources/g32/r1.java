package g32;

import android.content.Context;
import wq4.kd;
import wq4.np1;
import wq4.oh5;
import wq4.op1;

/* loaded from: classes2.dex */
public final class r1 extends qp2.j {

    /* renamed from: t */
    public final String f235664t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(long j16, long j17, com.tencent.mm.protobuf.g liveCookies, String nonceId, int i16) {
        super(null, null, 2, null);
        kotlin.jvm.internal.o.g(liveCookies, "liveCookies");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        this.f235664t = "Finder.CgiFinderLiveJoinGameTeamPrepare";
        np1 np1Var = new np1();
        np1Var.set(1, i4.f235504a.a(6235));
        np1Var.set(2, Long.valueOf(j16));
        np1Var.set(3, Long.valueOf(j17));
        np1Var.set(5, liveCookies);
        np1Var.set(4, nonceId);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        np1Var.set(6, np2.c.e(context));
        np1Var.set(7, 2);
        np1Var.set(8, Integer.valueOf(i16));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = np1Var;
        op1 op1Var = new op1();
        op1Var.set(0, new kd());
        kd kdVar = (kd) op1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = op1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivejoingameteamprepare";
        lVar.f66577d = 6235;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveJoinGameTeamPrepare", "init feedId:" + j16 + ", liveId:" + j17 + ", nonceId:" + nonceId + ", liveCookies size:" + liveCookies.f181696a.length, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        op1 resp = (op1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f235664t, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }
}
