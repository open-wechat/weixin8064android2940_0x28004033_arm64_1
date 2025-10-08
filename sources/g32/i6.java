package g32;

import java.util.LinkedList;
import wq4.j31;
import wq4.k31;

/* loaded from: classes7.dex */
public final class i6 extends qp2.u {

    /* renamed from: g */
    public final com.tencent.mm.modelbase.o f235514g;

    /* renamed from: h */
    public com.tencent.mm.modelbase.u0 f235515h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i6(LinkedList reqItems) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(reqItems, "reqItems");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 6218;
        j31 j31Var = new j31();
        j31Var.set(1, i4.f235504a.a(6218));
        j31Var.set(2, reqItems);
        j31Var.set(4, k12.b.f285577e.A());
        lVar.f66574a = j31Var;
        lVar.f66575b = new k31();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetmsgsession";
        this.f235514g = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderSessionStatus", "NetSceneFinderSessionStatus", null);
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        if (i17 != 0 || i18 != 0) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            StringBuilder sb6 = new StringBuilder();
            sb6.append(i17);
            sb6.append(',');
            sb6.append(i18);
            g0Var.c(20492, 7L, sb6.toString());
            g0Var.B(1473L, 7L, 1L);
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f235515h;
        if (u0Var != null) {
            kotlin.jvm.internal.o.d(u0Var);
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235515h = u0Var;
        return dispatch(sVar, this.f235514g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6218;
    }
}
