package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import wq4.oj1;
import wq4.zz1;

/* loaded from: classes.dex */
public final class v3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fe f113371d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w3 f113372e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3(fe feVar, w3 w3Var) {
        super(2);
        this.f113371d = feVar;
        this.f113372e = w3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        oh5.f0 f0Var;
        zd2.f2 f2Var;
        oj1 oj1Var;
        y62.ta taVar;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String fansClubName = (String) obj2;
        kotlin.jvm.internal.o.g(fansClubName, "fansClubName");
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (zBooleanValue) {
            qb2.nc ncVar = qb2.nc.f334681a;
            LiveRoomControllerStore liveRoomControllerStore = qb2.nc.F;
            if (liveRoomControllerStore != null && (taVar = (y62.ta) liveRoomControllerStore.controller(y62.ta.class)) != null) {
                taVar.T3(zz1.kActionType_CreateFansClub);
            }
            fe feVar = this.f113371d;
            feVar.Q();
            zd2.f2 f2Var2 = (zd2.f2) ncVar.i(zd2.f2.class);
            if (f2Var2 == null || (oj1Var = f2Var2.f443767g) == null) {
                f0Var = null;
            } else {
                oj1Var.set(0, fansClubName);
                oj1Var.set(1, Boolean.TRUE);
                f0Var = f0Var2;
            }
            if (f0Var == null && (f2Var = (zd2.f2) ncVar.i(zd2.f2.class)) != null) {
                oj1 oj1Var2 = new oj1();
                oj1Var2.set(0, fansClubName);
                Boolean bool = Boolean.TRUE;
                oj1Var2.set(1, bool);
                oj1Var2.set(4, bool);
                f2Var.f443767g = oj1Var2;
            }
            tb2.e eVar = qb2.nc.E;
            if (eVar != null) {
                new rb2.r(((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) eVar.a(zd2.x0.class)).f444313m, ((zd2.x0) eVar.a(zd2.x0.class)).f444321u, np2.c.e(feVar.f111497e), 1, ((zd2.x0) eVar.a(zd2.x0.class)).f444314n, md2.k4.f304092a.e0(eVar), 1).j();
            }
            this.f113372e.c(true);
        }
        return f0Var2;
    }
}
