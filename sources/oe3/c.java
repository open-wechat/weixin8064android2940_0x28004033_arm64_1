package oe3;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.tencent.mm.plugin.performance.elf.AbstractProcessChecker;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes11.dex */
public class c implements Application.ActivityLifecycleCallbacks {

    /* renamed from: d, reason: collision with root package name */
    public String f319179d = "";

    /* renamed from: e, reason: collision with root package name */
    public boolean f319180e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f319181f = true;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AbstractProcessChecker f319182g;

    public c(AbstractProcessChecker abstractProcessChecker, b bVar) {
        this.f319182g = abstractProcessChecker;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (activity.getClass().getSimpleName().endsWith("WeChatSplashActivity")) {
            this.f319180e = true;
            m2.j(this.f319182g.e(), "WeChatSplashActivity was created!", null);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        if (x8.K0(this.f319179d)) {
            this.f319179d = activity.getClass().getName();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.f319179d = activity.getClass().getName();
        this.f319181f = true;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (x8.K0(this.f319179d)) {
            this.f319179d = activity.getClass().getName();
        }
        this.f319181f = false;
    }
}
