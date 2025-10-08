package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.plugin.appbrand.backgroundrunning.AppBrandBackgroundRunningOperationParcel;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class g0 implements com.tencent.mm.plugin.appbrand.backgroundrunning.u0 {

    /* renamed from: a */
    public final /* synthetic */ h0 f73670a;

    public g0(h0 h0Var) {
        this.f73670a = h0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.backgroundrunning.u0
    public void a(AppBrandBackgroundRunningOperationParcel appBrandBackgroundRunningOperationParcel) {
        k6 k6Var;
        if (appBrandBackgroundRunningOperationParcel != null && (k6Var = this.f73670a.f73674v) != null && k6Var.f70470m.equals(appBrandBackgroundRunningOperationParcel.f72515d) && this.f73670a.f73674v.f70472o.f72851g == appBrandBackgroundRunningOperationParcel.f72516e && appBrandBackgroundRunningOperationParcel.f72517f == 2 && appBrandBackgroundRunningOperationParcel.f72518g == 1) {
            h0 h0Var = this.f73670a;
            if (h0Var.B1()) {
                m2.j("MicroMsg.AppBrandLocationFloatBallHelper", "onBackgroundLocationStateChanged, add location state to float ball", null);
                wt.k0 k0Var = (wt.k0) bv4.n0.c(wt.k0.class);
                int i16 = h0Var.f87720d.H;
                ((vt.p0) k0Var).getClass();
                Boolean bool = ji1.w.f280213a;
                h0Var.d2(1 | i16);
                return;
            }
            m2.j("MicroMsg.AppBrandLocationFloatBallHelper", "onBackgroundLocationStateChanged, add passive location float ball", null);
            h0Var.c2(true);
            h0Var.Z1(true);
            wt.k0 k0Var2 = (wt.k0) bv4.n0.c(wt.k0.class);
            int i17 = h0Var.f87720d.H;
            ((vt.p0) k0Var2).getClass();
            Boolean bool2 = ji1.w.f280213a;
            h0Var.d2(1 | i17);
            h0Var.c1();
        }
    }
}
