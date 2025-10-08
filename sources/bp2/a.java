package bp2;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import java.util.List;
import kotlin.jvm.internal.o;
import qp2.j;
import wq4.kd;
import wq4.oh5;
import wq4.xe1;
import wq4.ye1;

/* loaded from: classes.dex */
public final class a extends j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(long j16, long j17, String objectNonceId, List choiceId, String votingId, byte[] bArr) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        o.g(objectNonceId, "objectNonceId");
        o.g(choiceId, "choiceId");
        o.g(votingId, "votingId");
        l lVar = new l();
        xe1 xe1Var = new xe1();
        xe1Var.set(1, i4.f235504a.a(7984));
        xe1Var.set(2, Long.valueOf(j16));
        xe1Var.set(3, Long.valueOf(j17));
        xe1Var.set(4, objectNonceId);
        if (bArr != null) {
            xe1Var.set(7, g.b(bArr));
        }
        xe1Var.getList(5).addAll(choiceId);
        xe1Var.set(6, votingId);
        lVar.f66574a = xe1Var;
        ye1 ye1Var = new ye1();
        ye1Var.set(0, new kd());
        kd kdVar = (kd) ye1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = ye1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderliveattendvoting";
        lVar.f66577d = 7984;
        k(lVar.a());
        m2.j("CgiFinderLiveAttendVoting", "[CgiFinderLiveAttendVoting] feedId=" + j17 + " liveId=" + j16 + ' ', null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, f fVar, n1 n1Var) {
        ye1 resp = (ye1) fVar;
        o.g(resp, "resp");
        m2.j("CgiFinderLiveAttendVoting", "[CgiFinderLiveAttendVoting] CgiEnd errType=" + i16 + " errCode=" + i17 + " errMsg=" + str, null);
    }
}
