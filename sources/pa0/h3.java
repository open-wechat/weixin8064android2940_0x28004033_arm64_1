package pa0;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.tencent.mm.plugin.ting.TingFlutterActivity;

/* loaded from: classes9.dex */
public final class h3 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: d */
    public final /* synthetic */ i3 f325975d;

    public h3(i3 i3Var) {
        this.f325975d = i3Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        kotlin.jvm.internal.o.g(activity, "activity");
        boolean zB = kotlin.jvm.internal.o.b(activity.getClass(), TingFlutterActivity.class);
        i3 i3Var = this.f325975d;
        if (zB) {
            activity.toString();
            i3Var.ga((TingFlutterActivity) activity);
            return;
        }
        if (i3Var.fa()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingFlutterActivityManagerService", "onActivityCreated activity: " + activity + ", taskId: " + activity.getTaskId() + ", currentTingTaskId: " + i3Var.f325981f + ", activityListAboveTing.size: " + i3Var.f325982g.size(), null);
            Integer num = i3Var.f325981f;
            int taskId = activity.getTaskId();
            if (num != null && num.intValue() == taskId) {
                i3Var.f325982g.add(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        i3 i3Var = this.f325975d;
        if (!kotlin.jvm.internal.o.b(activity, i3Var.f325980e)) {
            i3Var.f325982g.remove(activity);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingFlutterActivityManagerService", "onActivityDestroyed TingFlutterActivity destroy: " + activity, null);
        i3Var.ga(null);
        i3Var.f325982g.clear();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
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
