package g32;

import wq4.kd;
import wq4.ni1;
import wq4.oh5;
import wq4.oi1;

/* loaded from: classes2.dex */
public final class q1 extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final String f235652t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(long j16, long j17, com.tencent.mm.protobuf.g liveCookies, String finderUsername, String nonce_id, String dislikeId) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(liveCookies, "liveCookies");
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        kotlin.jvm.internal.o.g(nonce_id, "nonce_id");
        kotlin.jvm.internal.o.g(dislikeId, "dislikeId");
        this.f235652t = "Finder.CgiFinderLiveDislikeBanner";
        ni1 ni1Var = new ni1();
        ni1Var.set(1, i4.f235504a.a(4268));
        ni1Var.set(4, Long.valueOf(j16));
        ni1Var.set(5, Long.valueOf(j17));
        ni1Var.set(3, liveCookies);
        ni1Var.set(2, finderUsername);
        ni1Var.set(6, dislikeId);
        ni1Var.set(7, nonce_id);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = ni1Var;
        oi1 oi1Var = new oi1();
        oi1Var.set(0, new kd());
        kd kdVar = (kd) oi1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = oi1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivedislikebanner";
        lVar.f66577d = 4268;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveDislikeBanner", "init feedId:" + j16 + ", liveId:" + j17 + ", finderUsername:" + finderUsername + ", liveCookies size:" + liveCookies.f181696a.length + ", dislikeId:" + dislikeId, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        oi1 resp = (oi1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f235652t, "ljd [onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }
}
