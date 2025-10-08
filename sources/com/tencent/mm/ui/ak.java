package com.tencent.mm.ui;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.View;

/* loaded from: classes8.dex */
public class ak implements Application.ActivityLifecycleCallbacks {

    /* renamed from: d */
    public final /* synthetic */ Activity f185555d;

    /* renamed from: e */
    public final /* synthetic */ View f185556e;

    /* renamed from: f */
    public final /* synthetic */ Application f185557f;

    public ak(bk bkVar, Activity activity, View view, Application application) {
        this.f185555d = activity;
        this.f185556e = view;
        this.f185557f = application;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (this.f185555d == activity) {
            this.f185556e.setOnApplyWindowInsetsListener(null);
            this.f185557f.unregisterActivityLifecycleCallbacks(this);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }
}
