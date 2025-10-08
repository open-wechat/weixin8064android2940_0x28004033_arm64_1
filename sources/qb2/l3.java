package qb2;

import android.os.Bundle;
import wq4.qx1;

/* loaded from: classes3.dex */
public final class l3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ qd2.f0 f334584a;

    public l3(qd2.f0 f0Var) {
        this.f334584a = f0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.plugin.finder.live.view.k0 k0Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0 && (k0Var = nc.f334687d) != null) {
            aj0.b bVar = aj0.b.G2;
            Bundle bundle = new Bundle();
            qx1 qx1VarJ2 = md2.k4.f304092a.J2(this.f334584a);
            bundle.putByteArray("PARAM_FINDER_LIVE_PROMOTE_DATA", qx1VarJ2 != null ? qx1VarJ2.toByteArray() : null);
            k0Var.statusChange(bVar, bundle);
        }
        return oh5.f0.f319900a;
    }
}
