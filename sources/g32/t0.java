package g32;

import wq4.al2;
import wq4.h21;
import wq4.i21;
import wq4.kd;
import wq4.oh5;
import wq4.rq0;

/* loaded from: classes2.dex */
public final class t0 extends rb2.y {

    /* renamed from: u, reason: collision with root package name */
    public final String f235723u;

    /* renamed from: v, reason: collision with root package name */
    public final String f235724v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(String targetFinderUsername, long j16, long j17, String nonceId, int i16, String highLightId, al2 contextObj, int i17, boolean z16, com.tencent.mm.protobuf.g gVar, String requestUniqueCode) {
        super(contextObj);
        kotlin.jvm.internal.o.g(targetFinderUsername, "targetFinderUsername");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        kotlin.jvm.internal.o.g(highLightId, "highLightId");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        kotlin.jvm.internal.o.g(requestUniqueCode, "requestUniqueCode");
        this.f235723u = requestUniqueCode;
        this.f235724v = "Finder.CgiFinderGetLiveMsgWithOffset";
        h21 h21Var = new h21();
        i4 i4Var = i4.f235504a;
        h21Var.set(1, i4Var.a(5806));
        h21Var.set(3, targetFinderUsername);
        h21Var.set(2, Long.valueOf(j16));
        h21Var.set(4, Long.valueOf(j17));
        h21Var.set(5, nonceId);
        h21Var.set(10, highLightId);
        h21Var.set(6, Integer.valueOf(i17));
        h21Var.set(7, Boolean.valueOf(z16));
        h21Var.set(9, gVar);
        h21Var.set(8, Integer.valueOf(i16));
        i4Var.h((rq0) h21Var.getCustom(1), ph5.b0.c(new oh5.l(Integer.valueOf(contextObj.getInteger(5)), Long.valueOf(j17))), null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = h21Var;
        i21 i21Var = new i21();
        i21Var.set(0, new kd());
        kd kdVar = (kd) i21Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = i21Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetlivemsgwithoffset";
        lVar.f66577d = 5806;
        lVar.f66583j = true;
        lVar.f66584k = 25000;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderGetLiveMsgWithOffset", "CgiFinderGetLiveMsg init " + h21Var.getLong(2) + ", object_id:" + ah0.v.t(h21Var.getLong(4)) + ", nonce_id:" + h21Var.getString(5) + ", offset:" + h21Var.getInteger(6) + ", continual:" + h21Var.getBoolean(7) + ", username:" + h21Var.getString(3) + ", scene:" + h21Var.getInteger(8) + ",requestUniqueCode:" + requestUniqueCode, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        i21 resp = (i21) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        resp.set(9, this.f235723u);
        String str2 = this.f235724v;
        long j16 = this.f344078t;
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + ' ', null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(j16, 22L);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(j16, 23L);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(j16, 21L);
    }
}
