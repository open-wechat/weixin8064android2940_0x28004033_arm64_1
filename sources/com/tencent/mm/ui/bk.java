package com.tencent.mm.ui;

import android.app.Activity;
import android.app.Application;
import android.view.View;

/* loaded from: classes8.dex */
public class bk implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f186389d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ck f186390e;

    public bk(ck ckVar, Activity activity) {
        this.f186390e = ckVar;
        this.f186389d = activity;
    }

    @Override // java.lang.Runnable
    public void run() {
        Activity activity = this.f186389d;
        View decorView = activity.getWindow().getDecorView();
        if (decorView == null) {
            return;
        }
        decorView.setOnApplyWindowInsetsListener(new zj(this));
        Application application = activity.getApplication();
        if (application == null) {
            return;
        }
        application.registerActivityLifecycleCallbacks(new ak(this, activity, decorView, application));
    }
}
