package g32;

import wq4.kd;
import wq4.oh5;
import wq4.yv0;
import wq4.zv0;

/* loaded from: classes.dex */
public final class y extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final String f235803t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(int i16, String contentId) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(contentId, "contentId");
        this.f235803t = "Finder.CgiFinderDeletePurchasedContent";
        yv0 yv0Var = new yv0();
        yv0Var.set(1, i4.f235504a.b(6662, this.f338750n));
        yv0Var.set(2, Integer.valueOf(i16));
        yv0Var.set(3, contentId);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = yv0Var;
        zv0 zv0Var = new zv0();
        zv0Var.set(0, new kd());
        kd kdVar = (kd) zv0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = zv0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderdeletepurchasedcontent";
        lVar.f66577d = 9480;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderDeletePurchasedContent", "init " + yv0Var.getInteger(2) + ',' + yv0Var.getString(3), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        zv0 resp = (zv0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f235803t, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }
}
