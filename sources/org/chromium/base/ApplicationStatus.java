package org.chromium.base;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.Window;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.chromium.base.annotations.JNINamespace;

@JNINamespace("base::android")
/* loaded from: classes11.dex */
public class ApplicationStatus {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String CACHE_ACTIVITY_TASKID_KEY = "cache_activity_taskid_enabled";
    private static final String TOOLBAR_CALLBACK_WRAPPER_CLASS = "androidx.appcompat.app.ToolbarActionBar$ToolbarCallbackWrapper";
    private static Activity sActivity;
    private static ObserverList<ApplicationStateListener> sApplicationStateListeners;
    private static ObserverList<ActivityStateListener> sGeneralActivityStateListeners;
    private static ApplicationStateListener sNativeApplicationStateListener;
    private static ObserverList<TaskVisibilityListener> sTaskVisibilityListeners;
    private static ObserverList<WindowFocusChangedListener> sWindowFocusListeners;
    private static final Map<Activity, ActivityInfo> sActivityInfo = Collections.synchronizedMap(new HashMap());
    public static final Map<Activity, Integer> sActivityTaskId = Collections.synchronizedMap(new HashMap());
    private static int sCurrentApplicationState = 0;

    /* renamed from: org.chromium.base.ApplicationStatus$1 */
    public class AnonymousClass1 implements WindowFocusChangedListener {
        @Override // org.chromium.base.ApplicationStatus.WindowFocusChangedListener
        public void onWindowFocusChanged(Activity activity, boolean z16) {
            int stateForActivity;
            if (!z16 || activity == ApplicationStatus.sActivity || (stateForActivity = ApplicationStatus.getStateForActivity(activity)) == 6 || stateForActivity == 5) {
                return;
            }
            ApplicationStatus.sActivity = activity;
        }
    }

    /* renamed from: org.chromium.base.ApplicationStatus$2 */
    public class AnonymousClass2 implements Application.ActivityLifecycleCallbacks {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        private void checkCallback(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            ApplicationStatus.onStateChange(activity, 1);
            activity.getWindow().setCallback(ApplicationStatus.createWindowCallbackProxy(activity, activity.getWindow().getCallback()));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            ApplicationStatus.onStateChange(activity, 6);
            checkCallback(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            ApplicationStatus.onStateChange(activity, 4);
            checkCallback(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            ApplicationStatus.onStateChange(activity, 3);
            checkCallback(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            checkCallback(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            ApplicationStatus.onStateChange(activity, 2);
            checkCallback(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            ApplicationStatus.onStateChange(activity, 5);
            checkCallback(activity);
        }
    }

    /* renamed from: org.chromium.base.ApplicationStatus$3 */
    public class AnonymousClass3 implements Runnable {

        /* renamed from: org.chromium.base.ApplicationStatus$3$1 */
        public class AnonymousClass1 implements ApplicationStateListener {
            public AnonymousClass1() {
            }

            @Override // org.chromium.base.ApplicationStatus.ApplicationStateListener
            public void onApplicationStateChange(int i16) {
                ApplicationStatusJni.get().onApplicationStateChange(i16);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ApplicationStatus.sNativeApplicationStateListener != null) {
                return;
            }
            ApplicationStatus.sNativeApplicationStateListener = new ApplicationStateListener() { // from class: org.chromium.base.ApplicationStatus.3.1
                public AnonymousClass1() {
                }

                @Override // org.chromium.base.ApplicationStatus.ApplicationStateListener
                public void onApplicationStateChange(int i16) {
                    ApplicationStatusJni.get().onApplicationStateChange(i16);
                }
            };
            ApplicationStatus.registerApplicationStateListener(ApplicationStatus.sNativeApplicationStateListener);
        }
    }

    public static class ActivityInfo {
        private ObserverList<ActivityStateListener> mListeners;
        private int mStatus;

        public /* synthetic */ ActivityInfo(a aVar) {
            this();
        }

        public ObserverList<ActivityStateListener> getListeners() {
            return this.mListeners;
        }

        public int getStatus() {
            return this.mStatus;
        }

        public void setStatus(int i16) {
            this.mStatus = i16;
        }

        private ActivityInfo() {
            this.mStatus = 6;
            this.mListeners = new ObserverList<>();
        }
    }

    public interface ActivityStateListener {
        void onActivityStateChange(Activity activity, int i16);
    }

    public interface ApplicationStateListener {
        void onApplicationStateChange(int i16);
    }

    public interface Natives {
        void onApplicationStateChange(int i16);
    }

    public interface TaskVisibilityListener {
        void onTaskVisibilityChanged(int i16, boolean z16);
    }

    public static class WindowCallbackProxy implements InvocationHandler {
        private final Activity mActivity;
        private final Window.Callback mCallback;

        public WindowCallbackProxy(Activity activity, Window.Callback callback) {
            this.mCallback = callback;
            this.mActivity = activity;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            if (method.getName().equals("onWindowFocusChanged") && objArr.length == 1) {
                Object obj2 = objArr[0];
                if (obj2 instanceof Boolean) {
                    onWindowFocusChanged(((Boolean) obj2).booleanValue());
                    return null;
                }
            }
            try {
                return method.invoke(this.mCallback, objArr);
            } catch (InvocationTargetException e16) {
                if (e16.getCause() instanceof AbstractMethodError) {
                    throw e16.getCause();
                }
                throw e16;
            }
        }

        public void onWindowFocusChanged(boolean z16) {
            this.mCallback.onWindowFocusChanged(z16);
            if (ApplicationStatus.sWindowFocusListeners != null) {
                Iterator it = ApplicationStatus.sWindowFocusListeners.iterator();
                while (it.hasNext()) {
                    ((WindowFocusChangedListener) it.next()).onWindowFocusChanged(this.mActivity, z16);
                }
            }
        }
    }

    public interface WindowFocusChangedListener {
        void onWindowFocusChanged(Activity activity, boolean z16);
    }

    private ApplicationStatus() {
    }

    public static Window.Callback createWindowCallbackProxy(Activity activity, Window.Callback callback) {
        return (Window.Callback) Proxy.newProxyInstance(Window.Callback.class.getClassLoader(), new Class[]{Window.Callback.class}, new WindowCallbackProxy(activity, callback));
    }

    public static void destroyForJUnitTests() {
        Map<Activity, ActivityInfo> map = sActivityInfo;
        synchronized (map) {
            ObserverList<ApplicationStateListener> observerList = sApplicationStateListeners;
            if (observerList != null) {
                observerList.clear();
            }
            ObserverList<ActivityStateListener> observerList2 = sGeneralActivityStateListeners;
            if (observerList2 != null) {
                observerList2.clear();
            }
            ObserverList<TaskVisibilityListener> observerList3 = sTaskVisibilityListeners;
            if (observerList3 != null) {
                observerList3.clear();
            }
            map.clear();
            ObserverList<WindowFocusChangedListener> observerList4 = sWindowFocusListeners;
            if (observerList4 != null) {
                observerList4.clear();
            }
            sCurrentApplicationState = 0;
            sActivity = null;
            sNativeApplicationStateListener = null;
        }
    }

    private static int determineApplicationStateLocked() {
        Iterator<ActivityInfo> it = sActivityInfo.values().iterator();
        boolean z16 = false;
        boolean z17 = false;
        while (it.hasNext()) {
            int status = it.next().getStatus();
            if (status != 4 && status != 5 && status != 6) {
                return 1;
            }
            if (status == 4) {
                z16 = true;
            } else if (status == 5) {
                z17 = true;
            }
        }
        if (z16) {
            return 2;
        }
        return z17 ? 3 : 4;
    }

    public static Activity getLastTrackedFocusedActivity() {
        return sActivity;
    }

    public static List<Activity> getRunningActivities() {
        ArrayList arrayList;
        Map<Activity, ActivityInfo> map = sActivityInfo;
        synchronized (map) {
            arrayList = new ArrayList(map.keySet());
        }
        return arrayList;
    }

    public static int getStateForActivity(Activity activity) {
        ActivityInfo activityInfo;
        if (activity == null || (activityInfo = sActivityInfo.get(activity)) == null) {
            return 6;
        }
        return activityInfo.getStatus();
    }

    public static int getStateForApplication() {
        int i16;
        synchronized (sActivityInfo) {
            i16 = sCurrentApplicationState;
        }
        return i16;
    }

    public static int getTaskId(Activity activity) {
        if (!isCachingEnabled()) {
            return activity.getTaskId();
        }
        Map<Activity, Integer> map = sActivityTaskId;
        if (!map.containsKey(activity)) {
            synchronized (map) {
                map.put(activity, Integer.valueOf(activity.getTaskId()));
            }
        }
        return map.get(activity).intValue();
    }

    public static boolean hasVisibleActivities() {
        int stateForApplication = getStateForApplication();
        return stateForApplication == 1 || stateForApplication == 2;
    }

    public static void initialize(Application application) {
        synchronized (sActivityInfo) {
            sCurrentApplicationState = 4;
        }
        registerWindowFocusChangedListener(new WindowFocusChangedListener() { // from class: org.chromium.base.ApplicationStatus.1
            @Override // org.chromium.base.ApplicationStatus.WindowFocusChangedListener
            public void onWindowFocusChanged(Activity activity, boolean z16) {
                int stateForActivity;
                if (!z16 || activity == ApplicationStatus.sActivity || (stateForActivity = ApplicationStatus.getStateForActivity(activity)) == 6 || stateForActivity == 5) {
                    return;
                }
                ApplicationStatus.sActivity = activity;
            }
        });
        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: org.chromium.base.ApplicationStatus.2
            static final /* synthetic */ boolean $assertionsDisabled = false;

            private void checkCallback(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                ApplicationStatus.onStateChange(activity, 1);
                activity.getWindow().setCallback(ApplicationStatus.createWindowCallbackProxy(activity, activity.getWindow().getCallback()));
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
                ApplicationStatus.onStateChange(activity, 6);
                checkCallback(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                ApplicationStatus.onStateChange(activity, 4);
                checkCallback(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                ApplicationStatus.onStateChange(activity, 3);
                checkCallback(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                checkCallback(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                ApplicationStatus.onStateChange(activity, 2);
                checkCallback(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                ApplicationStatus.onStateChange(activity, 5);
                checkCallback(activity);
            }
        });
    }

    public static boolean isCachingEnabled() {
        StrictModeContext strictModeContextAllowDiskReads = StrictModeContext.allowDiskReads();
        try {
            boolean z16 = ContextUtils.getAppSharedPreferences().getBoolean(CACHE_ACTIVITY_TASKID_KEY, false);
            if (strictModeContextAllowDiskReads != null) {
                strictModeContextAllowDiskReads.close();
            }
            return z16;
        } catch (Throwable th6) {
            if (strictModeContextAllowDiskReads != null) {
                try {
                    strictModeContextAllowDiskReads.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
            }
            throw th6;
        }
    }

    public static boolean isEveryActivityDestroyed() {
        return sActivityInfo.isEmpty();
    }

    public static boolean isInitialized() {
        boolean z16;
        synchronized (sActivityInfo) {
            z16 = sCurrentApplicationState != 0;
        }
        return z16;
    }

    public static boolean isTaskVisible(int i16) {
        int status;
        for (Map.Entry<Activity, ActivityInfo> entry : sActivityInfo.entrySet()) {
            if (getTaskId(entry.getKey()) == i16 && ((status = entry.getValue().getStatus()) == 3 || status == 4)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0037 A[Catch: all -> 0x00c8, TryCatch #1 {, blocks: (B:86:0x0023, B:87:0x002b, B:89:0x0037, B:91:0x003e, B:92:0x0040, B:93:0x0046), top: B:136:0x0023 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void onStateChange(android.app.Activity r7, int r8) {
        /*
            if (r7 == 0) goto Lcb
            android.app.Activity r0 = org.chromium.base.ApplicationStatus.sActivity
            r1 = 1
            if (r0 == 0) goto Lf
            if (r8 == r1) goto Lf
            r0 = 3
            if (r8 == r0) goto Lf
            r0 = 2
            if (r8 != r0) goto L11
        Lf:
            org.chromium.base.ApplicationStatus.sActivity = r7
        L11:
            int r0 = getStateForApplication()
            int r2 = getTaskId(r7)
            boolean r2 = isTaskVisible(r2)
            java.util.Map<android.app.Activity, org.chromium.base.ApplicationStatus$ActivityInfo> r3 = org.chromium.base.ApplicationStatus.sActivityInfo
            monitor-enter(r3)
            r4 = 0
            if (r8 != r1) goto L2b
            org.chromium.base.ApplicationStatus$ActivityInfo r1 = new org.chromium.base.ApplicationStatus$ActivityInfo     // Catch: java.lang.Throwable -> Lc8
            r1.<init>()     // Catch: java.lang.Throwable -> Lc8
            r3.put(r7, r1)     // Catch: java.lang.Throwable -> Lc8
        L2b:
            java.lang.Object r1 = r3.get(r7)     // Catch: java.lang.Throwable -> Lc8
            org.chromium.base.ApplicationStatus$ActivityInfo r1 = (org.chromium.base.ApplicationStatus.ActivityInfo) r1     // Catch: java.lang.Throwable -> Lc8
            r1.setStatus(r8)     // Catch: java.lang.Throwable -> Lc8
            r5 = 6
            if (r8 != r5) goto L40
            r3.remove(r7)     // Catch: java.lang.Throwable -> Lc8
            android.app.Activity r6 = org.chromium.base.ApplicationStatus.sActivity     // Catch: java.lang.Throwable -> Lc8
            if (r7 != r6) goto L40
            org.chromium.base.ApplicationStatus.sActivity = r4     // Catch: java.lang.Throwable -> Lc8
        L40:
            int r4 = determineApplicationStateLocked()     // Catch: java.lang.Throwable -> Lc8
            org.chromium.base.ApplicationStatus.sCurrentApplicationState = r4     // Catch: java.lang.Throwable -> Lc8
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Lc8
            org.chromium.base.ObserverList r1 = r1.getListeners()
            java.util.Iterator r1 = r1.iterator()
        L4f:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L5f
            java.lang.Object r3 = r1.next()
            org.chromium.base.ApplicationStatus$ActivityStateListener r3 = (org.chromium.base.ApplicationStatus.ActivityStateListener) r3
            r3.onActivityStateChange(r7, r8)
            goto L4f
        L5f:
            org.chromium.base.ObserverList<org.chromium.base.ApplicationStatus$ActivityStateListener> r1 = org.chromium.base.ApplicationStatus.sGeneralActivityStateListeners
            if (r1 == 0) goto L77
            java.util.Iterator r1 = r1.iterator()
        L67:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L77
            java.lang.Object r3 = r1.next()
            org.chromium.base.ApplicationStatus$ActivityStateListener r3 = (org.chromium.base.ApplicationStatus.ActivityStateListener) r3
            r3.onActivityStateChange(r7, r8)
            goto L67
        L77:
            int r1 = getTaskId(r7)
            boolean r1 = isTaskVisible(r1)
            if (r1 == r2) goto L9d
            org.chromium.base.ObserverList<org.chromium.base.ApplicationStatus$TaskVisibilityListener> r2 = org.chromium.base.ApplicationStatus.sTaskVisibilityListeners
            if (r2 == 0) goto L9d
            java.util.Iterator r2 = r2.iterator()
        L89:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L9d
            java.lang.Object r3 = r2.next()
            org.chromium.base.ApplicationStatus$TaskVisibilityListener r3 = (org.chromium.base.ApplicationStatus.TaskVisibilityListener) r3
            int r4 = getTaskId(r7)
            r3.onTaskVisibilityChanged(r4, r1)
            goto L89
        L9d:
            int r1 = getStateForApplication()
            if (r1 == r0) goto Lbb
            org.chromium.base.ObserverList<org.chromium.base.ApplicationStatus$ApplicationStateListener> r0 = org.chromium.base.ApplicationStatus.sApplicationStateListeners
            if (r0 == 0) goto Lbb
            java.util.Iterator r0 = r0.iterator()
        Lab:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto Lbb
            java.lang.Object r2 = r0.next()
            org.chromium.base.ApplicationStatus$ApplicationStateListener r2 = (org.chromium.base.ApplicationStatus.ApplicationStateListener) r2
            r2.onApplicationStateChange(r1)
            goto Lab
        Lbb:
            java.util.Map<android.app.Activity, java.lang.Integer> r0 = org.chromium.base.ApplicationStatus.sActivityTaskId
            monitor-enter(r0)
            if (r8 != r5) goto Lc3
            r0.remove(r7)     // Catch: java.lang.Throwable -> Lc5
        Lc3:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc5
            return
        Lc5:
            r7 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc5
            throw r7
        Lc8:
            r7 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Lc8
            throw r7
        Lcb:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "null activity is not supported"
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.base.ApplicationStatus.onStateChange(android.app.Activity, int):void");
    }

    public static void onStateChangeForTesting(Activity activity, int i16) {
        onStateChange(activity, i16);
    }

    public static boolean reachesWindowCallback(Window.Callback callback) throws SecurityException {
        if (callback == null) {
            return false;
        }
        if (callback.getClass().getName().equals("androidx.appcompat.app.p0")) {
            return true;
        }
        if (Proxy.isProxyClass(callback.getClass())) {
            return Proxy.getInvocationHandler(callback) instanceof WindowCallbackProxy;
        }
        for (Class<?> superclass = callback.getClass(); superclass != Object.class; superclass = superclass.getSuperclass()) {
            for (Field field : superclass.getDeclaredFields()) {
                if (field.getType().isAssignableFrom(Window.Callback.class)) {
                    boolean zIsAccessible = field.isAccessible();
                    field.setAccessible(true);
                    try {
                        Window.Callback callback2 = (Window.Callback) field.get(callback);
                        field.setAccessible(zIsAccessible);
                        if (reachesWindowCallback(callback2)) {
                            return true;
                        }
                    } catch (IllegalAccessException unused) {
                        field.setAccessible(zIsAccessible);
                    } catch (Throwable th6) {
                        field.setAccessible(zIsAccessible);
                        throw th6;
                    }
                }
            }
        }
        return false;
    }

    public static void registerApplicationStateListener(ApplicationStateListener applicationStateListener) {
        if (sApplicationStateListeners == null) {
            sApplicationStateListeners = new ObserverList<>();
        }
        sApplicationStateListeners.addObserver(applicationStateListener);
    }

    public static void registerStateListenerForActivity(ActivityStateListener activityStateListener, Activity activity) {
        sActivityInfo.get(activity).getListeners().addObserver(activityStateListener);
    }

    public static void registerStateListenerForAllActivities(ActivityStateListener activityStateListener) {
        if (sGeneralActivityStateListeners == null) {
            sGeneralActivityStateListeners = new ObserverList<>();
        }
        sGeneralActivityStateListeners.addObserver(activityStateListener);
    }

    public static void registerTaskVisibilityListener(TaskVisibilityListener taskVisibilityListener) {
        if (sTaskVisibilityListeners == null) {
            sTaskVisibilityListeners = new ObserverList<>();
        }
        sTaskVisibilityListeners.addObserver(taskVisibilityListener);
    }

    private static void registerThreadSafeNativeApplicationStateListener() {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: org.chromium.base.ApplicationStatus.3

            /* renamed from: org.chromium.base.ApplicationStatus$3$1 */
            public class AnonymousClass1 implements ApplicationStateListener {
                public AnonymousClass1() {
                }

                @Override // org.chromium.base.ApplicationStatus.ApplicationStateListener
                public void onApplicationStateChange(int i16) {
                    ApplicationStatusJni.get().onApplicationStateChange(i16);
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                if (ApplicationStatus.sNativeApplicationStateListener != null) {
                    return;
                }
                ApplicationStatus.sNativeApplicationStateListener = new ApplicationStateListener() { // from class: org.chromium.base.ApplicationStatus.3.1
                    public AnonymousClass1() {
                    }

                    @Override // org.chromium.base.ApplicationStatus.ApplicationStateListener
                    public void onApplicationStateChange(int i16) {
                        ApplicationStatusJni.get().onApplicationStateChange(i16);
                    }
                };
                ApplicationStatus.registerApplicationStateListener(ApplicationStatus.sNativeApplicationStateListener);
            }
        });
    }

    public static void registerWindowFocusChangedListener(WindowFocusChangedListener windowFocusChangedListener) {
        if (sWindowFocusListeners == null) {
            sWindowFocusListeners = new ObserverList<>();
        }
        sWindowFocusListeners.addObserver(windowFocusChangedListener);
    }

    public static void resetActivitiesForInstrumentationTests() {
        Map<Activity, ActivityInfo> map = sActivityInfo;
        synchronized (map) {
            Iterator it = new HashSet(map.keySet()).iterator();
            while (it.hasNext()) {
                onStateChangeForTesting((Activity) it.next(), 6);
            }
        }
    }

    public static void setCachingEnabled(boolean z16) {
        ContextUtils.getAppSharedPreferences().edit().putBoolean(CACHE_ACTIVITY_TASKID_KEY, z16).apply();
    }

    public static void unregisterActivityStateListener(ActivityStateListener activityStateListener) {
        ObserverList<ActivityStateListener> observerList = sGeneralActivityStateListeners;
        if (observerList != null) {
            observerList.removeObserver(activityStateListener);
        }
        Map<Activity, ActivityInfo> map = sActivityInfo;
        synchronized (map) {
            Iterator<ActivityInfo> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().getListeners().removeObserver(activityStateListener);
            }
        }
    }

    public static void unregisterApplicationStateListener(ApplicationStateListener applicationStateListener) {
        ObserverList<ApplicationStateListener> observerList = sApplicationStateListeners;
        if (observerList == null) {
            return;
        }
        observerList.removeObserver(applicationStateListener);
    }

    public static void unregisterTaskVisibilityListener(TaskVisibilityListener taskVisibilityListener) {
        ObserverList<TaskVisibilityListener> observerList = sTaskVisibilityListeners;
        if (observerList == null) {
            return;
        }
        observerList.removeObserver(taskVisibilityListener);
    }

    public static void unregisterWindowFocusChangedListener(WindowFocusChangedListener windowFocusChangedListener) {
        ObserverList<WindowFocusChangedListener> observerList = sWindowFocusListeners;
        if (observerList == null) {
            return;
        }
        observerList.removeObserver(windowFocusChangedListener);
    }
}
