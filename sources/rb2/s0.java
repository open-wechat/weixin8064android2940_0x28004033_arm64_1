package rb2;

import g32.i4;
import wq4.kd;
import wq4.lm1;
import wq4.mm1;
import wq4.oh5;

/* loaded from: classes.dex */
public final class s0 extends y {

    /* renamed from: u, reason: collision with root package name */
    public final r0 f344047u;

    /* renamed from: v, reason: collision with root package name */
    public final String f344048v;

    /* renamed from: w, reason: collision with root package name */
    public int f344049w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(int i16, String finderUsername, long j16, long j17, byte[] bArr, String nonceId, String lotteryId, com.tencent.mm.protobuf.g gVar, r0 r0Var) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        kotlin.jvm.internal.o.g(lotteryId, "lotteryId");
        this.f344047u = r0Var;
        this.f344048v = "CgiFinderLiveGetLotteryRecord";
        lm1 lm1Var = new lm1();
        lm1Var.set(2, finderUsername);
        lm1Var.set(3, Long.valueOf(j16));
        lm1Var.set(4, Long.valueOf(j17));
        lm1Var.set(5, Long.valueOf(ah0.v.Y(nonceId)));
        lm1Var.set(6, lotteryId);
        lm1Var.set(7, gVar);
        lm1Var.set(1, i4.f235504a.a(5258));
        lm1Var.set(8, nonceId);
        lm1Var.set(9, com.tencent.mm.protobuf.g.b(bArr));
        lm1Var.set(10, Integer.valueOf(i16));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = lm1Var;
        mm1 mm1Var = new mm1();
        mm1Var.set(0, new kd());
        kd kdVar = (kd) mm1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = mm1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivegetlotteryrecord";
        lVar.f66577d = 5258;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("CgiFinderLiveGetLotteryRecord", "init scene:" + lm1Var.getInteger(10) + ",finderUsername:" + lm1Var.getString(2) + ",liveId:" + lm1Var.getLong(3) + ",objectId:" + lm1Var.getLong(4) + ",objectNonceId:" + lm1Var.getString(8) + ",lotteryId:" + lm1Var.getString(6) + ",lastBuffer:" + lm1Var.getByteString(7) + ",live_cookies:" + lm1Var.getByteString(9), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        mm1 resp = (mm1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        String str2 = "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread();
        String str3 = this.f344048v;
        com.tencent.mm.sdk.platformtools.m2.j(str3, str2, null);
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(str3, "result:" + ah0.b0.g(resp), null);
        }
        r0 r0Var = this.f344047u;
        if (r0Var != null) {
            r0Var.a(i16, i17, str, resp);
        }
    }
}
