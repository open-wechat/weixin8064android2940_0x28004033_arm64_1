package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.plugin.appbrand.backgroundrunning.AppBrandBackgroundRunningOperationParcel;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class j1 implements com.tencent.mm.plugin.appbrand.backgroundrunning.u0 {

    /* renamed from: a */
    public final /* synthetic */ l1 f73687a;

    public j1(l1 l1Var) {
        this.f73687a = l1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.backgroundrunning.u0
    public void a(AppBrandBackgroundRunningOperationParcel appBrandBackgroundRunningOperationParcel) {
        k6 k6Var;
        if (appBrandBackgroundRunningOperationParcel != null && (k6Var = this.f73687a.f73693v) != null && k6Var.f70470m.equals(appBrandBackgroundRunningOperationParcel.f72515d) && this.f73687a.f73693v.f70472o.f72851g == appBrandBackgroundRunningOperationParcel.f72516e && appBrandBackgroundRunningOperationParcel.f72517f == 16 && appBrandBackgroundRunningOperationParcel.f72518g == 1) {
            l1 l1Var = this.f73687a;
            if (l1Var.B1()) {
                m2.j("MicroMsg.AppBrand.AppBrandVoIP1v1FloatBallHelper", "onVOIPStateChanged, already add this float ball, so update state", null);
                l1Var.d2(l1Var.w2());
                return;
            }
            m2.j("MicroMsg.AppBrand.AppBrandVoIP1v1FloatBallHelper", "onVOIPStateChanged, add passive float ball", null);
            l1Var.c2(true);
            l1Var.Z1(false);
            l1Var.d2(l1Var.w2());
            l1Var.c1();
        }
    }
}
