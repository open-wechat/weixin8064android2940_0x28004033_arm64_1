package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.app.Activity;
import android.app.Instrumentation;
import android.content.DialogInterface;
import android.util.Log;
import com.tencent.mm.autogen.mmdata.rpt.WACarLicensePlateAuthLogStruct;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import com.tencent.mm.plugin.appbrand.nc;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.car_license_plate.ui.CarLicensePlateListViewContract$ViewModel;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class j5 implements am1.b1, nc {

    /* renamed from: a, reason: collision with root package name */
    public com.tencent.mm.plugin.appbrand.y f75135a;

    /* renamed from: c, reason: collision with root package name */
    public w4 f75137c;

    /* renamed from: d, reason: collision with root package name */
    public am1.z0 f75138d;

    /* renamed from: e, reason: collision with root package name */
    public kb1.z f75139e;

    /* renamed from: f, reason: collision with root package name */
    public DialogInterface f75140f;

    /* renamed from: i, reason: collision with root package name */
    public final i5 f75143i;

    /* renamed from: b, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f75136b = kotlinx.coroutines.y0.b();

    /* renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f75141g = new AtomicBoolean(false);

    /* renamed from: h, reason: collision with root package name */
    public final WACarLicensePlateAuthLogStruct f75142h = new WACarLicensePlateAuthLogStruct();

    /* renamed from: j, reason: collision with root package name */
    public final x4 f75144j = new x4(this);

    public j5(com.tencent.mm.plugin.appbrand.y yVar, v4 v4Var) {
        this.f75135a = yVar;
        this.f75143i = new i5(v4Var, this);
    }

    @Override // am1.b1
    public void a(am1.a1 request) {
        kotlin.jvm.internal.o.g(request, "request");
        if (am1.a1.f4322d == request) {
            com.tencent.mm.plugin.appbrand.y yVar = this.f75135a;
            AppBrandRuntime runtime = yVar != null ? yVar.getRuntime() : null;
            if (runtime == null) {
                return;
            }
            da1.k kVar = new da1.k();
            kVar.f209391d = new d5(runtime);
            kVar.b(runtime);
            this.f75140f = kVar;
        }
    }

    @Override // am1.b1
    public kotlinx.coroutines.x0 b() {
        return this.f75136b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0132  */
    /* JADX WARN: Type inference failed for: r15v0, types: [ph5.p0] */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v1, types: [kb1.z] */
    @Override // am1.b1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(com.tencent.mm.plugin.car_license_plate.api.entity.MMCarLicensePlateInfo r20) {
        /*
            Method dump skipped, instructions count: 530
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.auth.j5.c(com.tencent.mm.plugin.car_license_plate.api.entity.MMCarLicensePlateInfo):void");
    }

    @Override // am1.b1
    public void d(zl1.f exception) {
        kotlin.jvm.internal.o.g(exception, "exception");
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCarLicensePlateChooserViewController", "onRenderError(" + exception + ')', null);
        bm1.g.b(exception);
        if ((exception.f446023g instanceof zl1.i) && this.f75137c == null) {
            this.f75143i.a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000d  */
    @Override // am1.b1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.app.Activity e() {
        /*
            r3 = this;
            com.tencent.mm.plugin.appbrand.y r0 = r3.f75135a
            r1 = 0
            if (r0 == 0) goto La
            nb1.g r0 = r0.e0()
            goto Lb
        La:
            r0 = r1
        Lb:
            if (r0 != 0) goto Lf
        Ld:
            r0 = r1
            goto L24
        Lf:
            boolean r2 = r0 instanceof com.tencent.mm.plugin.appbrand.platform.window.activity.r0
            if (r2 == 0) goto L16
            com.tencent.mm.plugin.appbrand.platform.window.activity.r0 r0 = (com.tencent.mm.plugin.appbrand.platform.window.activity.r0) r0
            goto L24
        L16:
            boolean r2 = r0 instanceof nb1.o
            if (r2 == 0) goto Ld
            nb1.o r0 = (nb1.o) r0
            nb1.g r0 = r0.f309631d
            boolean r2 = r0 instanceof com.tencent.mm.plugin.appbrand.platform.window.activity.r0
            if (r2 == 0) goto Ld
            com.tencent.mm.plugin.appbrand.platform.window.activity.r0 r0 = (com.tencent.mm.plugin.appbrand.platform.window.activity.r0) r0
        L24:
            if (r0 == 0) goto L2c
            android.app.Activity r0 = r0.r()
            if (r0 != 0) goto L38
        L2c:
            com.tencent.mm.plugin.appbrand.y r0 = r3.f75135a
            if (r0 == 0) goto L34
            android.content.Context r1 = r0.getContext()
        L34:
            android.app.Activity r0 = mt4.a.a(r1)
        L38:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.auth.j5.e():android.app.Activity");
    }

    @Override // com.tencent.mm.plugin.appbrand.nc
    public void f(AppBrandRuntime appBrandRuntime, AppBrandInitConfig appBrandInitConfig) {
        if (appBrandRuntime != null) {
            appBrandRuntime.H.remove(this);
        }
        g(false);
    }

    public final void g(boolean z16) {
        AppBrandRuntime runtime;
        r11.h hVar;
        if (this.f75141g.getAndSet(true)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCarLicensePlateChooserViewController", "dismiss stack:" + Log.getStackTraceString(new Throwable()), null);
        com.tencent.mm.plugin.appbrand.y yVar = this.f75135a;
        p5 p5Var = yVar instanceof p5 ? (p5) yVar : null;
        if (p5Var != null) {
            p5Var.n(this.f75144j);
        }
        com.tencent.mm.plugin.appbrand.y yVar2 = this.f75135a;
        if (yVar2 != null && (runtime = yVar2.getRuntime()) != null && (hVar = runtime.M) != null) {
            hVar.c(this.f75144j);
        }
        this.f75141g.set(true);
        kotlinx.coroutines.y0.e(this.f75136b, null, 1, null);
        kb1.z zVar = this.f75139e;
        if (zVar != null) {
            if (zVar == null) {
                kotlin.jvm.internal.o.o("listHalfScreenDialog");
                throw null;
            }
            com.tencent.mm.plugin.appbrand.y yVar3 = this.f75135a;
            kotlin.jvm.internal.o.d(yVar3);
            zVar.o(yVar3);
        }
        DialogInterface dialogInterface = this.f75140f;
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        this.f75140f = null;
        this.f75135a = null;
        if (z16) {
            this.f75142h.k();
        }
    }

    public final CarLicensePlateListViewContract$ViewModel h() {
        am1.z0 z0Var = this.f75138d;
        if (z0Var != null) {
            return ((am1.p1) z0Var).b();
        }
        kotlin.jvm.internal.o.o("viewPresenter");
        throw null;
    }

    public final void i(CarLicensePlateListViewContract$ViewModel carLicensePlateListViewContract$ViewModel, di5.l lVar) {
        Activity activityE = e();
        if (activityE != null) {
            kotlinx.coroutines.l.d(this.f75136b, null, null, new f5(activityE, carLicensePlateListViewContract$ViewModel, lVar, null), 3, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCarLicensePlateChooserViewController", "startListUI get NULL activity", null);
        if (lVar != null) {
            lVar.invoke(new Instrumentation.ActivityResult(0, null));
        }
    }
}
