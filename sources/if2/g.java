package if2;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import kotlin.jvm.internal.o;
import qp2.j;
import wq4.al2;
import wq4.kd;
import wq4.n74;
import wq4.o74;
import wq4.oh5;

/* loaded from: classes2.dex */
public final class g extends j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(al2 al2Var, String finderUsername, int i16, int i17, long j16, long j17) {
        super(null, null, 3, null);
        o.g(finderUsername, "finderUsername");
        n74 n74Var = new n74();
        n74Var.f405454d = i4.f235504a.b(22720, al2Var);
        n74Var.f405455e = finderUsername;
        n74Var.f405456f = i16;
        n74Var.f405457g = i17;
        n74Var.f405458h = j16;
        n74Var.f405459i = j17;
        l lVar = new l();
        lVar.f66574a = n74Var;
        o74 o74Var = new o74();
        o74Var.setBaseResponse(new kd());
        kd baseResponse = o74Var.getBaseResponse();
        if (baseResponse != null) {
            baseResponse.f403045e = new oh5();
        }
        lVar.f66575b = o74Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/managefindermemberuser";
        lVar.f66577d = 22720;
        k(lVar.a());
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        o74 resp = (o74) fVar;
        o.g(resp, "resp");
        m2.j("Cgi.FinderManagerMemberUserCgi", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }
}
