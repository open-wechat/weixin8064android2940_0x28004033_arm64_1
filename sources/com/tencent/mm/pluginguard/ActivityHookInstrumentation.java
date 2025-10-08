package com.tencent.mm.pluginguard;

import android.app.Activity;
import android.app.Application;
import android.app.Instrumentation;
import android.app.UiAutomation;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.PersistableBundle;
import android.os.TestLooperManager;
import android.view.KeyEvent;
import android.view.MotionEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.n0;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001JN\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/pluginguard/ActivityHookInstrumentation;", "Landroid/app/Instrumentation;", "Landroid/content/Context;", "who", "Landroid/os/IBinder;", "contextThread", "token", "Landroid/app/Activity;", "target", "Landroid/content/Intent;", "intent", "", "requestCode", "Landroid/os/Bundle;", "options", "Landroid/app/Instrumentation$ActivityResult;", "execStartActivity", "compat_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class ActivityHookInstrumentation extends Instrumentation {
    @Override // android.app.Instrumentation
    public TestLooperManager acquireLooperManager(Looper looper) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void addMonitor(Instrumentation.ActivityMonitor activityMonitor) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void addResults(Bundle bundle) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void callActivityOnCreate(Activity activity, Bundle bundle) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void callActivityOnDestroy(Activity activity) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void callActivityOnNewIntent(Activity activity, Intent intent) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void callActivityOnPause(Activity activity) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void callActivityOnPictureInPictureRequested(Activity activity) {
        o.g(activity, "activity");
        throw null;
    }

    @Override // android.app.Instrumentation
    public void callActivityOnPostCreate(Activity activity, Bundle bundle) {
        o.g(activity, "activity");
        throw null;
    }

    @Override // android.app.Instrumentation
    public void callActivityOnRestart(Activity activity) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void callActivityOnRestoreInstanceState(Activity activity, Bundle savedInstanceState) {
        o.g(activity, "activity");
        o.g(savedInstanceState, "savedInstanceState");
        throw null;
    }

    @Override // android.app.Instrumentation
    public void callActivityOnResume(Activity activity) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void callActivityOnSaveInstanceState(Activity activity, Bundle outState) {
        o.g(activity, "activity");
        o.g(outState, "outState");
        throw null;
    }

    @Override // android.app.Instrumentation
    public void callActivityOnStart(Activity activity) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void callActivityOnStop(Activity activity) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void callActivityOnUserLeaving(Activity activity) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void callApplicationOnCreate(Application application) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public boolean checkMonitorHit(Instrumentation.ActivityMonitor activityMonitor, int i16) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void endPerformanceSnapshot() {
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0049 A[Catch: all -> 0x0096, TryCatch #0 {all -> 0x0096, blocks: (B:3:0x0001, B:6:0x000e, B:8:0x0014, B:11:0x001c, B:12:0x002b, B:14:0x0031, B:31:0x007a, B:34:0x008c, B:36:0x0092, B:37:0x0095, B:19:0x0049, B:20:0x0054, B:22:0x005a), top: B:49:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.app.Instrumentation.ActivityResult execStartActivity(android.content.Context r19, android.os.IBinder r20, android.os.IBinder r21, android.app.Activity r22, android.content.Intent r23, int r24, android.os.Bundle r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginguard.ActivityHookInstrumentation.execStartActivity(android.content.Context, android.os.IBinder, android.os.IBinder, android.app.Activity, android.content.Intent, int, android.os.Bundle):android.app.Instrumentation$ActivityResult");
    }

    @Override // android.app.Instrumentation
    public void finish(int i16, Bundle bundle) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public Bundle getAllocCounts() {
        throw null;
    }

    @Override // android.app.Instrumentation
    public Bundle getBinderCounts() {
        throw null;
    }

    @Override // android.app.Instrumentation
    public ComponentName getComponentName() {
        throw null;
    }

    @Override // android.app.Instrumentation
    public Context getContext() {
        throw null;
    }

    @Override // android.app.Instrumentation
    public String getProcessName() {
        throw null;
    }

    @Override // android.app.Instrumentation
    public Context getTargetContext() {
        throw null;
    }

    @Override // android.app.Instrumentation
    public UiAutomation getUiAutomation() {
        throw null;
    }

    @Override // android.app.Instrumentation
    public boolean invokeContextMenuAction(Activity activity, int i16, int i17) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public boolean invokeMenuActionSync(Activity activity, int i16, int i17) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public boolean isProfiling() {
        throw null;
    }

    @Override // android.app.Instrumentation
    public Activity newActivity(Class cls, Context context, IBinder iBinder, Application application, Intent intent, ActivityInfo activityInfo, CharSequence charSequence, Activity activity, String str, Object obj) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public Application newApplication(ClassLoader classLoader, String str, Context context) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void onCreate(Bundle bundle) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void onDestroy() {
        throw null;
    }

    @Override // android.app.Instrumentation
    public boolean onException(Object obj, Throwable th6) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void onStart() {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void removeMonitor(Instrumentation.ActivityMonitor activityMonitor) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void runOnMainSync(Runnable runnable) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void sendCharacterSync(int i16) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void sendKeyDownUpSync(int i16) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void sendKeySync(KeyEvent keyEvent) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void sendPointerSync(MotionEvent motionEvent) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void sendStatus(int i16, Bundle bundle) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void sendStringSync(String str) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void sendTrackballEventSync(MotionEvent motionEvent) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void setAutomaticPerformanceSnapshots() {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void setInTouchMode(boolean z16) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void start() {
        throw null;
    }

    @Override // android.app.Instrumentation
    public Activity startActivitySync(Intent intent) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void startAllocCounting() {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void startPerformanceSnapshot() {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void startProfiling() {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void stopAllocCounting() {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void stopProfiling() {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void waitForIdle(Runnable runnable) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void waitForIdleSync() {
        throw null;
    }

    @Override // android.app.Instrumentation
    public Activity waitForMonitor(Instrumentation.ActivityMonitor activityMonitor) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public Activity waitForMonitorWithTimeout(Instrumentation.ActivityMonitor activityMonitor, long j16) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public Instrumentation.ActivityMonitor addMonitor(IntentFilter intentFilter, Instrumentation.ActivityResult activityResult, boolean z16) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void callActivityOnCreate(Activity activity, Bundle bundle, PersistableBundle persistableBundle) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public void callActivityOnPostCreate(Activity activity, Bundle bundle, PersistableBundle persistableBundle) {
        o.g(activity, "activity");
        throw null;
    }

    @Override // android.app.Instrumentation
    public void callActivityOnRestoreInstanceState(Activity activity, Bundle bundle, PersistableBundle persistableBundle) {
        o.g(activity, "activity");
        throw null;
    }

    @Override // android.app.Instrumentation
    public void callActivityOnSaveInstanceState(Activity activity, Bundle outState, PersistableBundle outPersistentState) {
        o.g(activity, "activity");
        o.g(outState, "outState");
        o.g(outPersistentState, "outPersistentState");
        throw null;
    }

    @Override // android.app.Instrumentation
    public UiAutomation getUiAutomation(int i16) {
        throw null;
    }

    @Override // android.app.Instrumentation
    public Activity newActivity(ClassLoader classLoader, String str, Intent intent) {
        n0.M(null, str);
        throw null;
    }

    @Override // android.app.Instrumentation
    public Activity startActivitySync(Intent intent, Bundle bundle) {
        o.g(intent, "intent");
        throw null;
    }

    @Override // android.app.Instrumentation
    public Instrumentation.ActivityMonitor addMonitor(String str, Instrumentation.ActivityResult activityResult, boolean z16) {
        throw null;
    }
}
