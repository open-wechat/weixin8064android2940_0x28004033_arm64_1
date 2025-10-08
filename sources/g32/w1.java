package g32;

import wq4.g02;
import wq4.h02;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes2.dex */
public final class w1 extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final String f235770t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(long j16, long j17, String nonceId, String invitation_id, int i16) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        kotlin.jvm.internal.o.g(invitation_id, "invitation_id");
        this.f235770t = "Finder.CgiFinderLiveRespondGameInvitation";
        g02 g02Var = new g02();
        g02Var.set(1, i4.f235504a.a(6625));
        g02Var.set(3, Long.valueOf(j16));
        g02Var.set(2, Long.valueOf(j17));
        g02Var.set(4, nonceId);
        g02Var.set(6, invitation_id);
        g02Var.set(5, Integer.valueOf(i16));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = g02Var;
        h02 h02Var = new h02();
        h02Var.set(0, new kd());
        kd kdVar = (kd) h02Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = h02Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderliverespondgameinvitation";
        lVar.f66577d = 6625;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveRespondGameInvitation", "init feedId:" + j16 + ", liveId:" + j17 + ", object_nonce_id:" + nonceId + ", linvitation_id:" + invitation_id, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        h02 resp = (h02) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f235770t, "ljd [onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }
}
