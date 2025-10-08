package g32;

import android.content.Context;
import wq4.do1;
import wq4.eo1;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes2.dex */
public final class t3 extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final String f235725t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3(long j16, long j17, com.tencent.mm.protobuf.g liveCookies, String nonceId, String str) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(liveCookies, "liveCookies");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        this.f235725t = "Finder.CgiFinderliveGetTeamupGiftPrepare";
        do1 do1Var = new do1();
        do1Var.set(1, i4.f235504a.a(6863));
        do1Var.set(2, Long.valueOf(j16));
        do1Var.set(3, Long.valueOf(j17));
        do1Var.set(4, liveCookies);
        do1Var.set(5, nonceId);
        do1Var.set(8, str == null ? "" : str);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        do1Var.set(6, np2.c.e(context));
        do1Var.set(7, 2);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = do1Var;
        eo1 eo1Var = new eo1();
        eo1Var.set(0, new kd());
        kd kdVar = (kd) eo1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = eo1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivegetteamupgiftprepare";
        lVar.f66577d = 6863;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderliveGetTeamupGiftPrepare", "init feedId:" + j16 + ", liveId:" + j17 + ", object_nonce_id:" + nonceId + ", reddot_id:" + str, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        eo1 resp = (eo1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f235725t, "ljd [onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }
}
