package rb2;

import g32.i4;
import wq4.jl1;
import wq4.kd;
import wq4.kl1;
import wq4.oh5;
import wq4.zl1;

/* loaded from: classes.dex */
public final class o0 extends y {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(String finder_username, com.tencent.mm.protobuf.g gVar, long j16, long j17, String str, int i16, zl1 reqBuffer) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(finder_username, "finder_username");
        kotlin.jvm.internal.o.g(reqBuffer, "reqBuffer");
        jl1 jl1Var = new jl1();
        jl1Var.set(1, i4.f235504a.b(4119, this.f338750n));
        jl1Var.set(2, finder_username);
        jl1Var.set(3, gVar);
        jl1Var.set(4, Long.valueOf(j16));
        jl1Var.set(5, Long.valueOf(j17));
        jl1Var.set(6, str);
        jl1Var.set(7, Integer.valueOf(i16));
        jl1Var.set(8, j42.b.a(reqBuffer));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveGetDeliveryDetail", "#init objectId=" + j16 + " liveId=" + j17 + " objectNonceId=" + str + " cmdId=" + i16 + " reqBuffer.package_id=" + reqBuffer.getString(0), null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = jl1Var;
        kl1 kl1Var = new kl1();
        kl1Var.set(0, new kd());
        kd kdVar = (kd) kl1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = kl1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivegetdeliverydetail";
        lVar.f66577d = 4119;
        k(lVar.a());
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        kl1 resp = (kl1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        StringBuilder sb6 = new StringBuilder("#onCgiEnd errType=");
        sb6.append(i16);
        sb6.append(" errCode=");
        sb6.append(i17);
        sb6.append(" errMsg=");
        sb6.append(str);
        sb6.append(", cmd_id:");
        sb6.append(resp.getInteger(1));
        sb6.append(" resp_buffer:");
        com.tencent.mm.protobuf.g byteString = resp.getByteString(2);
        sb6.append(byteString != null ? byteString.i() : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveGetDeliveryDetail", sb6.toString(), null);
    }
}
