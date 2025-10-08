package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.plugin.appbrand.backgroundrunning.AppBrandBackgroundRunningOperationParcel;

/* loaded from: classes8.dex */
public class r0 implements com.tencent.mm.plugin.appbrand.backgroundrunning.u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f73710a;

    public r0(c1 c1Var) {
        this.f73710a = c1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.backgroundrunning.u0
    public void a(AppBrandBackgroundRunningOperationParcel appBrandBackgroundRunningOperationParcel) {
        if (appBrandBackgroundRunningOperationParcel != null && this.f73710a.f73646w.f70470m.equals(appBrandBackgroundRunningOperationParcel.f72515d) && this.f73710a.f73646w.f70472o.f72851g == appBrandBackgroundRunningOperationParcel.f72516e && appBrandBackgroundRunningOperationParcel.f72517f == 64) {
            int i16 = appBrandBackgroundRunningOperationParcel.f72518g;
            if (i16 == 1) {
                c1.w2(this.f73710a);
            } else if (i16 == 2 || i16 == 3) {
                this.f73710a.F2();
            }
        }
    }
}
