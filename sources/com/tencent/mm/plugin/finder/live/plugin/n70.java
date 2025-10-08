package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import wq4.cu2;
import wq4.dq2;
import wq4.eq2;
import wq4.qx1;

/* loaded from: classes3.dex */
public final class n70 extends qb2.y8 {

    /* renamed from: b */
    public final /* synthetic */ dq2 f107531b;

    /* renamed from: c */
    public final /* synthetic */ y70 f107532c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n70(dq2 dq2Var, y70 y70Var, Class cls) {
        super(cls);
        this.f107531b = dq2Var;
        this.f107532c = y70Var;
    }

    @Override // qb2.y8
    public void b(com.tencent.mm.protobuf.f fVar) {
        eq2 result = (eq2) fVar;
        kotlin.jvm.internal.o.g(result, "result");
        String string = result.getString(1);
        y70 y70Var = this.f107532c;
        if (string != null) {
            if (string.length() > 0) {
                com.tencent.mm.sdk.platformtools.m2.j(y70Var.f109107t, "update request id: ".concat(string), null);
                ((zd2.v0) y70Var.S0().a(zd2.v0.class)).z6(string);
            }
        }
        dq2 dq2Var = this.f107531b;
        if (dq2Var.getInteger(2) == 1) {
            dq2Var.set(2, 0);
            qb2.nc.f334695h.h(2, dq2Var);
        }
        sf2.j5 j5Var = ((zd2.c6) y70Var.S0().a(zd2.c6.class)).f443668w;
        cu2 cu2Var = (cu2) result.getCustom(0);
        boolean z16 = j5Var instanceof qd2.m0;
        String str = y70Var.f109107t;
        if (z16 && cu2Var != null) {
            qd2.m0 m0Var = (qd2.m0) j5Var;
            if (cu2Var.getLong(0) == m0Var.f335607w) {
                m0Var.f335606v = cu2Var;
                com.tencent.mm.sdk.platformtools.m2.j(str, "[updateCouponBubble] " + m0Var, null);
                aj0.b bVar = aj0.b.G2;
                Bundle bundle = new Bundle();
                qx1 qx1VarJ2 = md2.k4.f304092a.J2(m0Var);
                bundle.putByteArray("PARAM_FINDER_LIVE_PROMOTE_DATA", qx1VarJ2 != null ? qx1VarJ2.toByteArray() : null);
                y70Var.f109104q.statusChange(bVar, bundle);
                return;
            }
        }
        StringBuilder sb6 = new StringBuilder("update fail,resp:");
        Object obj = cu2Var;
        if (cu2Var == null) {
            obj = "";
        }
        sb6.append(ah0.b0.b(obj));
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
    }
}
