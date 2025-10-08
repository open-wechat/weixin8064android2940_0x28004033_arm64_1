package qb2;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes.dex */
public final class gc extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final gc f334398d = new gc();

    public gc() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        ((Number) obj2).intValue();
        nc ncVar = nc.f334681a;
        LiveRoomControllerStore liveRoomControllerStore = nc.F;
        if (liveRoomControllerStore != null) {
            d72.y.f208552a.g(liveRoomControllerStore);
        }
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        if ((k0Var == null || k0Var.isDestroyed()) ? false : true) {
            com.tencent.mm.plugin.finder.live.view.k0 k0Var2 = nc.f334687d;
            if (k0Var2 != null) {
                aj0.c.e(k0Var2, aj0.b.f3742b4, null, 2, null);
            }
        } else {
            tb2.e eVar = nc.E;
            if (eVar != null) {
                ncVar.l0(eVar, true, aj0.b.f3745c4, null, ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0));
            }
        }
        zd2.v0 v0Var = (zd2.v0) ncVar.i(zd2.v0.class);
        if (v0Var != null) {
            v0Var.K4 = 0;
        }
        return oh5.f0.f319900a;
    }
}
