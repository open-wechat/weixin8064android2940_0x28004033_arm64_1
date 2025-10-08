package if2;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import kotlin.jvm.internal.o;
import qp2.j;
import wq4.al2;
import wq4.am2;
import wq4.kd;
import wq4.oh5;
import wq4.zl2;

/* loaded from: classes9.dex */
public final class i extends j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(al2 al2Var, String finderUsername, String query, com.tencent.mm.protobuf.g gVar) {
        super(null, null, 3, null);
        o.g(finderUsername, "finderUsername");
        o.g(query, "query");
        zl2 zl2Var = new zl2();
        zl2Var.f416164d = i4.f235504a.b(7645, al2Var);
        zl2Var.f416165e = finderUsername;
        byte[] bytes = query.getBytes(wk5.c.f393260a);
        o.f(bytes, "getBytes(...)");
        zl2Var.f416166f = new com.tencent.mm.protobuf.g(bytes, 0, bytes.length);
        zl2Var.f416167g = gVar;
        l lVar = new l();
        lVar.f66574a = zl2Var;
        am2 am2Var = new am2();
        am2Var.setBaseResponse(new kd());
        kd baseResponse = am2Var.getBaseResponse();
        if (baseResponse != null) {
            baseResponse.f403045e = new oh5();
        }
        lVar.f66575b = am2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findersearchmemberzone";
        lVar.f66577d = 7645;
        k(lVar.a());
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        am2 resp = (am2) fVar;
        o.g(resp, "resp");
        m2.j("Cgi.FinderSearchMemberZoneCgi", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }
}
