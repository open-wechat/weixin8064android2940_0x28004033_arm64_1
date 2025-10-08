package am1;

import android.app.Activity;
import com.tencent.mm.plugin.car_license_plate.ui.CarLicensePlateListViewContract$ViewModel;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class p1 implements z0 {

    /* renamed from: a, reason: collision with root package name */
    public final zl1.g f4410a;

    /* renamed from: b, reason: collision with root package name */
    public b1 f4411b;

    /* renamed from: c, reason: collision with root package name */
    public CarLicensePlateListViewContract$ViewModel f4412c;

    public p1(zl1.g scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        this.f4410a = scene;
    }

    public final kotlinx.coroutines.x0 a() {
        kotlinx.coroutines.x0 x0VarB;
        b1 b1Var = this.f4411b;
        return (b1Var == null || (x0VarB = b1Var.b()) == null) ? kotlinx.coroutines.y0.b() : x0VarB;
    }

    public CarLicensePlateListViewContract$ViewModel b() {
        CarLicensePlateListViewContract$ViewModel carLicensePlateListViewContract$ViewModel = this.f4412c;
        if (carLicensePlateListViewContract$ViewModel != null) {
            return carLicensePlateListViewContract$ViewModel;
        }
        kotlin.jvm.internal.o.o("_viewModel");
        throw null;
    }

    public void c(CarLicensePlateListViewContract$ViewModel model) {
        kotlin.jvm.internal.o.g(model, "model");
        this.f4412c = model;
        if (kotlin.jvm.internal.o.b(null, b().f89253d)) {
            e();
            return;
        }
        b1 b1Var = this.f4411b;
        if (b1Var != null) {
            b1Var.c(b().f89253d);
        }
    }

    public void d() {
        Activity activityE;
        b1 b1Var = this.f4411b;
        if (b1Var == null || (activityE = b1Var.e()) == null) {
            m2.e("MicroMsg.CarLicensePlateListViewPresenter", "startEditUIForCreate get NULL activity", null);
        } else {
            kotlinx.coroutines.l.d(a(), null, null, new i1(activityE, this, null), 3, null);
        }
    }

    public final void e() {
        kotlinx.coroutines.l.d(a(), null, null, new o1(this, !kotlin.jvm.internal.o.b(null, b().f89253d), null), 3, null);
    }
}
