package bp2;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import kotlin.jvm.internal.o;
import qp2.j;
import wq4.bi1;
import wq4.ci1;
import wq4.kd;
import wq4.m62;
import wq4.oh5;

/* loaded from: classes.dex */
public final class b extends j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(long j16, long j17, String objectNonceId, m62 m62Var, int i16) {
        super(null, null, 3, null);
        o.g(objectNonceId, "objectNonceId");
        l lVar = new l();
        bi1 bi1Var = new bi1();
        bi1Var.set(1, i4.f235504a.a(9620));
        bi1Var.set(2, Long.valueOf(j16));
        bi1Var.set(3, Long.valueOf(j17));
        bi1Var.set(4, objectNonceId);
        bi1Var.set(5, m62Var);
        bi1Var.set(6, Integer.valueOf(i16));
        lVar.f66574a = bi1Var;
        ci1 ci1Var = new ci1();
        ci1Var.set(0, new kd());
        kd kdVar = (kd) ci1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = ci1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivecreatevoting";
        lVar.f66577d = 9620;
        k(lVar.a());
        m2.j("CgiFinderLiveCreateVoting", "[CgiFinderLiveCreateVoting] feedId=" + j17 + " liveId=" + j16 + ' ', null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, f fVar, n1 n1Var) {
        ci1 resp = (ci1) fVar;
        o.g(resp, "resp");
        m2.j("CgiFinderLiveCreateVoting", "[CgiFinderLiveCreateVoting] CgiEnd errType=" + i16 + " errCode=" + i17 + " errMsg=" + str, null);
    }
}
