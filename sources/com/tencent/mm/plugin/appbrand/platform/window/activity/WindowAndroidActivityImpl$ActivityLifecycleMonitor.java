package com.tencent.mm.plugin.appbrand.platform.window.activity;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes8.dex */
final class WindowAndroidActivityImpl$ActivityLifecycleMonitor implements androidx.lifecycle.x {

    /* renamed from: d, reason: collision with root package name */
    public final r0 f82475d;

    /* renamed from: e, reason: collision with root package name */
    public Activity f82476e;

    public WindowAndroidActivityImpl$ActivityLifecycleMonitor(r0 r0Var) {
        this.f82475d = r0Var;
    }

    public void a(Context context) {
        Activity activity = this.f82476e;
        if (activity != null) {
            ((AppCompatActivity) activity).getLifecycle().c(this);
        }
        Activity activityA = mt4.a.a(context);
        this.f82476e = activityA;
        if (activityA != null) {
            ((AppCompatActivity) activityA).getLifecycle().a(this);
        }
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_PAUSE)
    public void onPause() {
        this.f82475d.f82557o = true;
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_RESUME)
    public void onResume() {
        r0 r0Var = this.f82475d;
        r0Var.f82556n = false;
        r0Var.f82557o = false;
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_START)
    public void onStart() {
        this.f82475d.f82556n = false;
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_STOP)
    public void onStop() {
        r0 r0Var = this.f82475d;
        r0Var.f82556n = true;
        r0Var.f82557o = true;
    }
}
