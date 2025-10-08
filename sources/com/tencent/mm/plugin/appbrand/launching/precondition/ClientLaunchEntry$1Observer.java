package com.tencent.mm.plugin.appbrand.launching.precondition;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.plugin.appbrand.service.AppBrandUIEnterAnimationCompleteEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
class ClientLaunchEntry$1Observer extends IListener<AppBrandUIEnterAnimationCompleteEvent> implements Application.ActivityLifecycleCallbacks {

    /* renamed from: d */
    public final Application f80060d;

    /* renamed from: e */
    public final /* synthetic */ Context f80061e;

    /* renamed from: f */
    public final /* synthetic */ WeakReference f80062f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClientLaunchEntry$1Observer(q qVar, Context context, WeakReference weakReference) {
        super(com.tencent.mm.app.b0.f50648d);
        this.f80061e = context;
        this.f80062f = weakReference;
        Application application = (Application) context.getApplicationContext();
        this.f80060d = application;
        alive();
        application.registerActivityLifecycleCallbacks(this);
        this.__eventId = 551436157;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        Activity activity = (Activity) this.f80062f.get();
        if (activity != null) {
            activity.moveTaskToBack(true);
        }
        dead();
        this.f80060d.unregisterActivityLifecycleCallbacks(this);
        return false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (activity == this.f80062f.get()) {
            dead();
            this.f80060d.unregisterActivityLifecycleCallbacks(this);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (activity == this.f80062f.get()) {
            dead();
            this.f80060d.unregisterActivityLifecycleCallbacks(this);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        if (activity == this.f80062f.get()) {
            dead();
            this.f80060d.unregisterActivityLifecycleCallbacks(this);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }
}
