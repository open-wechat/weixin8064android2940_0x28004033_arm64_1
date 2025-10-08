package com.tencent.mm.plugin.appbrand.ui;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public enum a5 implements Application.ActivityLifecycleCallbacks, com.tencent.mm.plugin.appbrand.ui.banner.w {
    INSTANCE;


    /* renamed from: d */
    public int f84275d = Integer.MAX_VALUE;

    /* renamed from: e */
    public String f84276e;

    /* renamed from: f */
    public String f84277f;

    /* renamed from: g */
    public String f84278g;

    a5() {
    }

    public final void h() {
        this.f84275d = Integer.MAX_VALUE;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (activity instanceof AppBrandGuideUI) {
            h();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        ComponentName componentName;
        if ((activity instanceof AppBrandGuideUI) || (activity instanceof AppBrandLauncherUI)) {
            h();
        }
        if (rg0.j1.a()) {
            boolean z16 = true;
            if (this.f84275d == Integer.MAX_VALUE) {
                return;
            }
            ActivityManager.RunningTaskInfo runningTaskInfoZ = com.tencent.mm.sdk.platformtools.x8.z(activity, activity.getTaskId());
            if (runningTaskInfoZ == null || (componentName = runningTaskInfoZ.baseActivity) == null || (!componentName.getClassName().endsWith(".LauncherUI") && runningTaskInfoZ.baseActivity.getClassName().contains(".AppBrandUI"))) {
                z16 = false;
            }
            if (z16) {
                Intent intent = new Intent(activity, (Class<?>) AppBrandGuideUI.class);
                intent.putExtra("extras_key_type", this.f84275d);
                intent.putExtra("extras_key_appid", this.f84277f);
                intent.putExtra("extras_key_app_icon", this.f84278g);
                h();
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/AppBrandGuideUI$AppBrandGuideController", "onActivityResumed", "(Landroid/app/Activity;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                activity.startActivity((Intent) arrayList.get(0));
                ie0.a.f(activity, "com/tencent/mm/plugin/appbrand/ui/AppBrandGuideUI$AppBrandGuideController", "onActivityResumed", "(Landroid/app/Activity;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        }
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
