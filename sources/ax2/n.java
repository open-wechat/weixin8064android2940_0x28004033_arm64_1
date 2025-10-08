package ax2;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.PowerManager;
import com.tencent.mm.sdk.platformtools.c2;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class n implements Application.ActivityLifecycleCallbacks {

    /* renamed from: d */
    public final /* synthetic */ o f10264d;

    public n(o oVar) {
        this.f10264d = oVar;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        kotlin.jvm.internal.o.g(activity, "activity");
        k kVar = k.f10240a;
        String name = activity.getClass().getName();
        if ((kotlin.jvm.internal.o.b("com.tencent.mm.plugin.base.stub.WXShortcutEntryActivity", name) || kotlin.jvm.internal.o.b("WXShortcutEntryActivity", name)) && c2.g(activity.getIntent(), "type", 0) == 5) {
            k.f10253n = Boolean.TRUE;
            m2.j("MicroMsg.FinderPageEnterMonitor", "enter from finder Shortcut", null);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        String simpleName = activity.getClass().getSimpleName();
        this.f10264d.getClass();
        if (kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.feed.ui.FinderMultiTaskUI", simpleName) || kotlin.jvm.internal.o.b("FinderMultiTaskUI", simpleName)) {
            k kVar = k.f10240a;
            int iHashCode = activity.hashCode();
            m2.j("MicroMsg.FinderPageEnterMonitor", "onContentFloatBallActivityPause " + simpleName + ", " + iHashCode, null);
            k.f10250k.remove(Integer.valueOf(iHashCode));
        }
        PowerManager powerManager = (PowerManager) ((oh5.n) k.f10254o).getValue();
        boolean zIsInteractive = powerManager != null ? powerManager.isInteractive() : true;
        StringBuilder sb6 = new StringBuilder("onActivityPause ");
        sb6.append(!zIsInteractive);
        m2.j("MicroMsg.FinderPageEnterMonitor", sb6.toString(), null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        String simpleName = activity.getClass().getSimpleName();
        this.f10264d.getClass();
        if (kotlin.jvm.internal.o.b("com.tencent.mm.plugin.finder.feed.ui.FinderMultiTaskUI", simpleName) || kotlin.jvm.internal.o.b("FinderMultiTaskUI", simpleName)) {
            k kVar = k.f10240a;
            int iHashCode = activity.hashCode();
            m2.j("MicroMsg.FinderPageEnterMonitor", "onContentFloatBallActivityResume " + simpleName + ", " + iHashCode, null);
            k.f10250k.put(Integer.valueOf(iHashCode), k.f10249j);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
    }
}
