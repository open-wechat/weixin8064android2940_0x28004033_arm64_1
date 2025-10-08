package if2;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import kotlin.jvm.internal.o;
import qp2.j;
import wq4.al2;
import wq4.kd;
import wq4.mn0;
import wq4.nn0;
import wq4.oh5;

/* loaded from: classes2.dex */
public final class c extends j {

    /* renamed from: t */
    public final String f269759t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(al2 al2Var, String finderUsername, int i16) {
        super(null, null, 3, null);
        o.g(finderUsername, "finderUsername");
        this.f269759t = finderUsername;
        mn0 mn0Var = new mn0();
        mn0Var.f405042d = i4.f235504a.b(9537, al2Var);
        mn0Var.f405043e = finderUsername;
        mn0Var.f405044f = i16;
        l lVar = new l();
        lVar.f66574a = mn0Var;
        nn0 nn0Var = new nn0();
        nn0Var.setBaseResponse(new kd());
        kd baseResponse = nn0Var.getBaseResponse();
        if (baseResponse != null) {
            baseResponse.f403045e = new oh5();
        }
        lVar.f66575b = nn0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/fetchfindermemberstatus";
        lVar.f66577d = 9537;
        k(lVar.a());
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        nn0 resp = (nn0) fVar;
        o.g(resp, "resp");
        m2.j("Cgi.FinderFetchMemberStatusCgi", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + " memberStatus=" + resp.f405818d + " visitorStatus=" + resp.f405819e + " username=" + this.f269759t, null);
    }

    public /* synthetic */ c(al2 al2Var, String str, int i16, int i17, kotlin.jvm.internal.i iVar) {
        this((i17 & 1) != 0 ? null : al2Var, str, (i17 & 4) != 0 ? 0 : i16);
    }
}
