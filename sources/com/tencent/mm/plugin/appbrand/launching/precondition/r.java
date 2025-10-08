package com.tencent.mm.plugin.appbrand.launching.precondition;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchProxyUI;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.report.quality.u1;
import com.tencent.mm.plugin.appbrand.report.y2;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI;
import com.tencent.mm.plugin.appbrand.utils.s4;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.n9;

/* loaded from: classes8.dex */
public final class r extends a implements y {

    /* renamed from: i, reason: collision with root package name */
    public Intent f80147i;

    /* renamed from: m, reason: collision with root package name */
    public LaunchParcel f80148m;

    /* renamed from: n, reason: collision with root package name */
    public int f80149n = 0;

    public r(AppBrandLaunchProxyUI appBrandLaunchProxyUI, boolean z16) {
        setBaseContext(appBrandLaunchProxyUI);
        this.f80066f = z16;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.precondition.y
    public void a(Intent intent, Bundle bundle) {
        if (getBaseContext() != null && (getBaseContext() instanceof Activity)) {
            Activity activity = (Activity) getBaseContext();
            n9.e(activity.getWindow());
            n9.c(activity.getWindow(), true);
        }
        this.f80147i = intent;
        LaunchParcel launchParcel = (LaunchParcel) intent.getParcelableExtra("extra_launch_parcel");
        if (launchParcel == null) {
            e(null, null);
            return;
        }
        ((Activity) getBaseContext()).overridePendingTransition(0, 0);
        this.f80148m = launchParcel;
        String strF = launchParcel.f80016e;
        if (x8.K0(strF)) {
            strF = e0.f(launchParcel);
        }
        String strF2 = com.tencent.mm.plugin.appbrand.report.quality.s.f(launchParcel, strF, false);
        com.tencent.mm.plugin.appbrand.report.quality.s.g(launchParcel, strF2, strF);
        y2.f83335a.d(launchParcel, strF2);
        if (u1.a()) {
            u1.f83278a.g(strF, strF2);
            com.tencent.mm.plugin.appbrand.keylogger.w.j(KSProcessWeAppLaunch.class, strF);
            com.tencent.mm.plugin.appbrand.keylogger.w.a(KSProcessWeAppLaunch.class, strF, String.format("Network:%s", w4.l(this)));
        }
        this.f80068h = launchParcel;
        s4.b(new e(this, launchParcel, strF2));
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.precondition.y
    public boolean b() {
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.precondition.a
    public void e(AppBrandInitConfigWC appBrandInitConfigWC, AppBrandStatObject appBrandStatObject) {
        try {
            LaunchParcel launchParcel = this.f80148m;
            if (launchParcel != null && launchParcel.B != null) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("KEY_PRECONDITION_RESULT", appBrandInitConfigWC);
                this.f80148m.B.a(bundle);
            }
            if (appBrandInitConfigWC != null) {
                appBrandInitConfigWC.W1 = this.f80147i.getStringExtra("extra_launch_source_process_name");
            }
            super.e(appBrandInitConfigWC, appBrandStatObject);
        } finally {
            LaunchParcel launchParcel2 = this.f80148m;
            if (launchParcel2 != null) {
                com.tencent.luggage.sdk.launching.k.b(launchParcel2.B);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.precondition.a
    public boolean k(AppBrandInitConfigWC appBrandInitConfigWC, AppBrandStatObject appBrandStatObject) throws ClassNotFoundException {
        Class<?> cls;
        try {
            String stringExtra = this.f80147i.getStringExtra("extra_launch_source_context");
            boolean z16 = x8.f182599a;
            if (stringExtra == null) {
                stringExtra = "";
            }
            cls = Class.forName(stringExtra);
        } catch (Exception unused) {
            cls = null;
        }
        if (cls == null || !AppBrandUI.class.isAssignableFrom(cls)) {
            return super.k(appBrandInitConfigWC, appBrandStatObject);
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.precondition.y
    public void onPause() {
        if (g()) {
            return;
        }
        if (c() && ((AppBrandLaunchProxyUI) getBaseContext()).isDestroyed()) {
            return;
        }
        j(new b(this), false);
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.precondition.y
    public void onResume() {
        int i16 = this.f80149n + 1;
        this.f80149n = i16;
        if (i16 <= 1 || g()) {
            return;
        }
        if (c() && ((AppBrandLaunchProxyUI) getBaseContext()).isDestroyed()) {
            return;
        }
        j(new b(this), false);
    }
}
