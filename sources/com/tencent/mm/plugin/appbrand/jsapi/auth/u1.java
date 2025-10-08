package com.tencent.mm.plugin.appbrand.jsapi.auth;

import com.tencent.mm.autogen.mmdata.rpt.WACarLicensePlateAuthLogStruct;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.car_license_plate.ui.CarLicensePlateListViewContract$ViewModel;

/* loaded from: classes8.dex */
public final class u1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f75281d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f75282e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v1 f75283f;

    public u1(com.tencent.mm.plugin.appbrand.y yVar, int i16, v1 v1Var) {
        this.f75281d = yVar;
        this.f75282e = i16;
        this.f75283f = v1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.appbrand.y yVar = this.f75281d;
        j5 j5Var = new j5(yVar, new t1(yVar, this.f75282e, this.f75283f));
        am1.p1 p1Var = new am1.p1(zl1.g.f446024e);
        j5Var.f75138d = p1Var;
        p1Var.f4411b = j5Var;
        p1Var.c(new CarLicensePlateListViewContract$ViewModel(null, false, null, false));
        com.tencent.mm.plugin.appbrand.y yVar2 = j5Var.f75135a;
        kotlin.jvm.internal.o.d(yVar2);
        WACarLicensePlateAuthLogStruct wACarLicensePlateAuthLogStruct = j5Var.f75142h;
        wACarLicensePlateAuthLogStruct.f58992d = wACarLicensePlateAuthLogStruct.b("AppId", yVar2.getAppId(), true);
        if (com.tencent.mm.plugin.appbrand.report.quality.c.b(yVar2.getAppId(), true) != null) {
            WACarLicensePlateAuthLogStruct wACarLicensePlateAuthLogStruct2 = j5Var.f75142h;
            wACarLicensePlateAuthLogStruct2.f58993e = r2.f83047i;
            wACarLicensePlateAuthLogStruct2.f58994f = r2.f83044f;
            wACarLicensePlateAuthLogStruct2.f58995g = r2.f83045g;
        }
        am1.z0 z0Var = j5Var.f75138d;
        if (z0Var == null) {
            kotlin.jvm.internal.o.o("viewPresenter");
            throw null;
        }
        CarLicensePlateListViewContract$ViewModel carLicensePlateListViewContract$ViewModelB = ((am1.p1) z0Var).b();
        carLicensePlateListViewContract$ViewModelB.f89255f = yVar2.getAppId();
        carLicensePlateListViewContract$ViewModelB.f89256g = yVar2.getRuntime().v0(v1.NAME);
        yVar2.getRuntime().M.a(j5Var.f75144j);
        p5 p5Var = yVar2 instanceof p5 ? (p5) yVar2 : null;
        if (p5Var != null) {
            p5Var.f(j5Var.f75144j);
        }
        yVar2.getRuntime().H.add(j5Var);
    }
}
