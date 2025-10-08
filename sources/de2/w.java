package de2;

import qb2.nc;
import wq4.ev0;

/* loaded from: classes3.dex */
public final class w extends kotlin.jvm.internal.q implements di5.u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f210554d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(k4 k4Var) {
        super(7);
        this.f210554d = k4Var;
    }

    @Override // di5.u
    public Object K(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        n82.b activityScope;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        String verifyUrl = (String) obj3;
        int iIntValue = ((Number) obj4).intValue();
        int iIntValue2 = ((Number) obj5).intValue();
        String errMsg = (String) obj6;
        ev0 resp = (ev0) obj7;
        kotlin.jvm.internal.o.g(verifyUrl, "verifyUrl");
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        kotlin.jvm.internal.o.g(resp, "resp");
        k4 k4Var = this.f210554d;
        kotlinx.coroutines.q2 q2Var = ((zd2.v0) k4Var.f389186a.a(zd2.v0.class)).f444231u5;
        kotlinx.coroutines.q2 q2VarD = null;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        zd2.v0 v0Var = (zd2.v0) k4Var.f389186a.a(zd2.v0.class);
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        if (k0Var != null && (activityScope = k0Var.getActivityScope()) != null) {
            q2VarD = kotlinx.coroutines.l.d(activityScope, null, null, new v(this.f210554d, zBooleanValue, iIntValue2, zBooleanValue2, verifyUrl, resp, iIntValue, errMsg, null), 3, null);
        }
        v0Var.f444231u5 = q2VarD;
        return oh5.f0.f319900a;
    }
}
