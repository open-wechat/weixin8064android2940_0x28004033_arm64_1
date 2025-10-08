package g32;

import wq4.al2;
import wq4.kd;
import wq4.mg2;
import wq4.ng2;
import wq4.oh5;
import wq4.rq0;

/* loaded from: classes2.dex */
public final class b2 extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final String f235371t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(String poiId, int i16, int i17, Long l16, boolean z16, al2 al2Var) {
        super(al2Var, null, 2, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(poiId, "poiId");
        this.f235371t = poiId;
        mg2 mg2Var = new mg2();
        mg2Var.set(2, poiId);
        mg2Var.set(3, Integer.valueOf(i17));
        i4 i4Var = i4.f235504a;
        mg2Var.set(1, i4Var.b(19576, al2Var));
        rq0 rq0Var = (rq0) mg2Var.getCustom(1);
        if (rq0Var != null) {
            rq0Var.set(1, Integer.valueOf(i16));
        }
        mg2Var.set(4, Integer.valueOf(z16 ? 1 : 0));
        if (l16 != null && l16.longValue() != 0) {
            i4Var.h((rq0) mg2Var.getCustom(1), ph5.b0.c(new oh5.l(Integer.valueOf(i16), l16)), null);
        }
        ng2 ng2Var = new ng2();
        ng2Var.set(0, new kd());
        kd kdVar = (kd) ng2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = mg2Var;
        lVar.f66575b = ng2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderpoibasicinfo";
        lVar.f66577d = 19576;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("CgiFinderPOIBasicInfo", "init CgiPoiBasicInfo poiId:" + poiId, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        ng2 resp = (ng2) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("CgiFinderPOIBasicInfo", "[onCgiBack] poiId:" + this.f235371t + " errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }
}
