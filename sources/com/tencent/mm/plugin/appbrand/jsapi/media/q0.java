package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.app.Activity;

/* loaded from: classes8.dex */
public final class q0 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ r0 f77149a;

    public q0(r0 r0Var) {
        this.f77149a = r0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        r0 r0Var = this.f77149a;
        Activity activityA = mt4.a.a(r0Var.f77175a.getF139119d());
        v vVar = v.f77244a;
        if (activityA == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.ChooseMediaWorkFlow", "step:startActivityForResult, context !is Activity", null);
            e65.u.b().a(new IllegalStateException("fail:internal error invalid android context"));
        } else {
            int iH = k7.f77067g.h();
            int i16 = r0Var.f77176b;
            if (i16 == iH) {
                e65.u.a(r0.b(r0Var));
            } else {
                if (i16 == k7.f77066f.h()) {
                    e65.u.a(r0.a(r0Var));
                } else {
                    e65.b bVarC = e65.u.c();
                    com.tencent.mm.ui.tools.m5 m5Var = new com.tencent.mm.ui.tools.m5(activityA);
                    m5Var.f197254e.A = new k0(bVarC);
                    m5Var.a(null, new l0(r0Var), new o0(r0Var, bVarC), new p0(bVarC));
                }
            }
        }
        return vVar;
    }
}
