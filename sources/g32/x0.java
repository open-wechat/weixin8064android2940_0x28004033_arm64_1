package g32;

import wq4.f31;
import wq4.g31;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes2.dex */
public final class x0 extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final String f235793t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(String md52) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(md52, "md5");
        this.f235793t = "Finder.CgiFinderGetMiaoJianVideoMeta";
        f31 f31Var = new f31();
        f31Var.set(1, i4.f235504a.a(4198));
        f31Var.set(2, f31Var.getString(2));
        f31Var.set(2, md52);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderGetMiaoJianVideoMeta", "CgiFinderGetMiaoJianVideoMeta md5:".concat(md52), null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = f31Var;
        g31 g31Var = new g31();
        g31Var.set(0, new kd());
        kd kdVar = (kd) g31Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = g31Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetmiaojianvideometa";
        lVar.f66577d = 4198;
        k(lVar.a());
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        g31 resp = (g31) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f235793t, "onCgiEnd errType:" + i16 + ", errCode:" + i17 + ", errMsg:" + str, null);
    }
}
