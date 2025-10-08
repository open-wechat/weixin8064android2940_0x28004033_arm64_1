package wk2;

import wq4.la0;

/* loaded from: classes3.dex */
public final class s3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ qd2.m0 f393066d;

    /* renamed from: e */
    public final /* synthetic */ b4 f393067e;

    /* renamed from: f */
    public final /* synthetic */ tb2.e f393068f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.plugin.i f393069g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(qd2.m0 m0Var, b4 b4Var, tb2.e eVar, com.tencent.mm.plugin.finder.live.plugin.i iVar) {
        super(0);
        this.f393066d = m0Var;
        this.f393067e = b4Var;
        this.f393068f = eVar;
        this.f393069g = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("open product from sku:");
        qd2.m0 m0Var = this.f393066d;
        la0 la0Var = m0Var.F;
        sb6.append(la0Var != null ? la0Var.getString(0) : null);
        sb6.append(" ,path:");
        la0 la0Var2 = m0Var.F;
        sb6.append(la0Var2 != null ? la0Var2.getString(1) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveShoppingViewHolder", sb6.toString(), null);
        b4 b4Var = this.f393067e;
        kotlinx.coroutines.x0 x0Var = b4Var.f20430d;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, null, null, new r3(b4Var, this.f393068f, this.f393066d, this.f393069g, null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}
