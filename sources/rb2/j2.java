package rb2;

import wq4.kd;
import wq4.l21;
import wq4.m21;
import wq4.oh5;
import wq4.rq0;

/* loaded from: classes.dex */
public final class j2 extends y {

    /* renamed from: u, reason: collision with root package name */
    public final String f343982u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(rq0 finderBaseRequest, long j16, String finderUsername, long j17, int i16, String str, int i17, i2 i2Var, String str2, int i18, com.tencent.mm.protobuf.g gVar, int i19, kotlin.jvm.internal.i iVar) {
        super(null, 1, null);
        String str3 = (i19 & 32) != 0 ? null : str;
        int i26 = (i19 & 64) != 0 ? 0 : i17;
        String str4 = (i19 & 256) != 0 ? null : str2;
        int i27 = (i19 & 512) != 0 ? 0 : i18;
        com.tencent.mm.protobuf.g gVar2 = (i19 & 1024) != 0 ? null : gVar;
        kotlin.jvm.internal.o.g(finderBaseRequest, "finderBaseRequest");
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        this.f343982u = "Finder.CgiFinderOnlineMember";
        l21 l21Var = new l21();
        l21Var.set(1, finderBaseRequest);
        l21Var.set(2, Long.valueOf(j16));
        l21Var.set(4, finderUsername);
        l21Var.set(3, Long.valueOf(j17));
        l21Var.set(6, Integer.valueOf(i16));
        l21Var.set(9, str3);
        l21Var.set(10, str4);
        l21Var.set(11, Integer.valueOf(i27));
        l21Var.set(12, Integer.valueOf(i26));
        l21Var.set(13, gVar2);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = l21Var;
        m21 m21Var = new m21();
        m21Var.set(0, new kd());
        kd kdVar = (kd) m21Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = m21Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetliveonlinemember";
        lVar.f66577d = 3603;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderOnlineMember", "[initReqResp] liveId =" + l21Var.getLong(2) + " finderUsername=" + l21Var.getString(4) + " scene=" + l21Var.getInteger(6) + " onlineMemBuf = " + l21Var.getByteString(13) + " micId=" + l21Var.getString(9) + " boardKey=" + l21Var.getString(10) + " boardType=" + l21Var.getInteger(11), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        m21 resp = (m21) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f343982u, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }
}
