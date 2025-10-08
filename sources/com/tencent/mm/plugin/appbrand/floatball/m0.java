package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.plugin.appbrand.backgroundrunning.AppBrandBackgroundRunningOperationParcel;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class m0 implements com.tencent.mm.plugin.appbrand.backgroundrunning.u0 {

    /* renamed from: a */
    public final /* synthetic */ o0 f73698a;

    public m0(o0 o0Var) {
        this.f73698a = o0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.backgroundrunning.u0
    public void a(AppBrandBackgroundRunningOperationParcel appBrandBackgroundRunningOperationParcel) {
        k6 k6Var;
        if (appBrandBackgroundRunningOperationParcel != null && (k6Var = this.f73698a.f73701v) != null && k6Var.f70470m.equals(appBrandBackgroundRunningOperationParcel.f72515d) && this.f73698a.f73701v.f70472o.f72851g == appBrandBackgroundRunningOperationParcel.f72516e && appBrandBackgroundRunningOperationParcel.f72517f == 4 && appBrandBackgroundRunningOperationParcel.f72518g == 1) {
            o0 o0Var = this.f73698a;
            if (o0Var.B1()) {
                m2.j("MicroMsg.AppBrand.AppBrandVOIPFloatBallHelper", "onVOIPStateChanged, already add this float ball, so update state", null);
                o0Var.d2(o0Var.w2());
                return;
            }
            m2.j("MicroMsg.AppBrand.AppBrandVOIPFloatBallHelper", "onVOIPStateChanged, add passive float ball", null);
            o0Var.c2(true);
            o0Var.Z1(true);
            o0Var.d2(o0Var.w2());
            o0Var.c1();
        }
    }
}
