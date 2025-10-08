package if2;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import kotlin.jvm.internal.o;
import qp2.j;
import wq4.al2;
import wq4.kd;
import wq4.oh5;
import wq4.x21;
import wq4.y21;

/* loaded from: classes2.dex */
public final class f extends j {

    /* renamed from: t, reason: collision with root package name */
    public int f269762t;

    /* JADX WARN: Illegal instructions before constructor call */
    public f(al2 al2Var, com.tencent.mm.protobuf.g gVar, String str, int i16, int i17, kotlin.jvm.internal.i iVar) {
        al2 al2Var2 = null;
        byte b16 = 0;
        byte b17 = 0;
        al2Var = (i17 & 1) != 0 ? null : al2Var;
        gVar = (i17 & 2) != 0 ? null : gVar;
        str = (i17 & 4) != 0 ? null : str;
        super(al2Var2, b17 == true ? 1 : 0, 3, b16 == true ? 1 : 0);
        x21 x21Var = new x21();
        x21Var.f413942d = i4.f235504a.b(10305, al2Var);
        x21Var.f413944f = gVar;
        x21Var.f413943e = str;
        l lVar = new l();
        lVar.f66574a = x21Var;
        y21 y21Var = new y21();
        y21Var.setBaseResponse(new kd());
        kd baseResponse = y21Var.getBaseResponse();
        if (baseResponse != null) {
            baseResponse.f403045e = new oh5();
        }
        lVar.f66575b = y21Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetmembercardlist";
        lVar.f66577d = 10305;
        k(lVar.a());
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        y21 resp = (y21) fVar;
        o.g(resp, "resp");
        m2.j("Cgi.FinderGetMemberCardListCgi", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }
}
