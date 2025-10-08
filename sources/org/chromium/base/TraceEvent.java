package org.chromium.base;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Looper;
import android.os.MessageQueue;
import android.util.Printer;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import org.chromium.base.annotations.JNINamespace;
import org.chromium.base.task.PostTask;
import org.chromium.build.annotations.MainDex;

@JNINamespace("base::android")
@MainDex
/* loaded from: classes11.dex */
public class TraceEvent implements AutoCloseable {
    private static volatile boolean sEnabled;
    private static boolean sEventNameFilteringEnabled;
    private static volatile boolean sUiThreadReady;
    private final String mName;

    public static class ActivityInfo {
        public String mActivityName;
        public ArrayList<ViewInfo> mViews = new ArrayList<>(125);

        public ActivityInfo(String str) {
            this.mActivityName = str;
        }
    }

    public static class BasicLooperMonitor implements Printer {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        static final String FILTERED_EVENT_NAME = "Looper.dispatch: EVENT_NAME_FILTERED";
        static final String LOOPER_TASK_PREFIX = "Looper.dispatch: ";
        private static final int SHORTEST_LOG_PREFIX_LENGTH = 18;
        private String mCurrentTarget;

        private static String getTarget(String str) {
            int iIndexOf = str.indexOf(40, SHORTEST_LOG_PREFIX_LENGTH);
            int iIndexOf2 = iIndexOf == -1 ? -1 : str.indexOf(41, iIndexOf);
            return iIndexOf2 != -1 ? str.substring(iIndexOf + 1, iIndexOf2) : "";
        }

        private static String getTargetName(String str) {
            int iIndexOf = str.indexOf(125, SHORTEST_LOG_PREFIX_LENGTH);
            int iIndexOf2 = iIndexOf == -1 ? -1 : str.indexOf(58, iIndexOf);
            if (iIndexOf2 == -1) {
                iIndexOf2 = str.length();
            }
            return iIndexOf != -1 ? str.substring(iIndexOf + 2, iIndexOf2) : "";
        }

        public static String getTraceEventName(String str) {
            if (TraceEvent.sEventNameFilteringEnabled) {
                return FILTERED_EVENT_NAME;
            }
            return LOOPER_TASK_PREFIX + getTarget(str) + "(" + getTargetName(str) + ")";
        }

        public void beginHandling(String str) {
            boolean zEnabled = EarlyTraceEvent.enabled();
            if (TraceEvent.sEnabled || zEnabled) {
                this.mCurrentTarget = getTraceEventName(str);
                if (TraceEvent.sEnabled) {
                    TraceEventJni.get().beginToplevel(this.mCurrentTarget);
                } else {
                    EarlyTraceEvent.begin(this.mCurrentTarget, true);
                }
            }
        }

        public void endHandling(String str) {
            boolean zEnabled = EarlyTraceEvent.enabled();
            if ((TraceEvent.sEnabled || zEnabled) && this.mCurrentTarget != null) {
                if (TraceEvent.sEnabled) {
                    TraceEventJni.get().endToplevel(this.mCurrentTarget);
                } else {
                    EarlyTraceEvent.end(this.mCurrentTarget, true);
                }
            }
            this.mCurrentTarget = null;
        }

        @Override // android.util.Printer
        public void println(String str) {
            if (str.startsWith(">")) {
                beginHandling(str);
            } else {
                endHandling(str);
            }
        }
    }

    public static final class IdleTracingLooperMonitor extends BasicLooperMonitor implements MessageQueue.IdleHandler {
        private static final long FRAME_DURATION_MILLIS = 16;
        private static final String IDLE_EVENT_NAME = "Looper.queueIdle";
        private static final long MIN_INTERESTING_BURST_DURATION_MILLIS = 48;
        private static final long MIN_INTERESTING_DURATION_MILLIS = 16;
        private static final String TAG = "TraceEvt_LooperMonitor";
        private boolean mIdleMonitorAttached;
        private long mLastIdleStartedAt;
        private long mLastWorkStartedAt;
        private int mNumIdlesSeen;
        private int mNumTasksSeen;
        private int mNumTasksSinceLastIdle;

        public /* synthetic */ IdleTracingLooperMonitor(h hVar) {
            this();
        }

        private final void syncIdleMonitoring() {
            if (TraceEvent.sEnabled && !this.mIdleMonitorAttached) {
                this.mLastIdleStartedAt = TimeUtils.elapsedRealtimeMillis();
                Looper.myQueue().addIdleHandler(this);
                this.mIdleMonitorAttached = true;
            } else {
                if (!this.mIdleMonitorAttached || TraceEvent.sEnabled) {
                    return;
                }
                Looper.myQueue().removeIdleHandler(this);
                this.mIdleMonitorAttached = false;
            }
        }

        private static void traceAndLog(int i16, String str) {
            TraceEvent.instant("TraceEvent.LooperMonitor:IdleStats", str);
            android.util.Log.println(i16, TAG, str);
        }

        @Override // org.chromium.base.TraceEvent.BasicLooperMonitor
        public final void beginHandling(String str) {
            if (this.mNumTasksSinceLastIdle == 0) {
                TraceEvent.end(IDLE_EVENT_NAME);
            }
            this.mLastWorkStartedAt = TimeUtils.elapsedRealtimeMillis();
            syncIdleMonitoring();
            super.beginHandling(str);
        }

        @Override // org.chromium.base.TraceEvent.BasicLooperMonitor
        public final void endHandling(String str) {
            long jElapsedRealtimeMillis = TimeUtils.elapsedRealtimeMillis() - this.mLastWorkStartedAt;
            if (jElapsedRealtimeMillis > 16) {
                traceAndLog(5, "observed a task that took " + jElapsedRealtimeMillis + "ms: " + str);
            }
            super.endHandling(str);
            syncIdleMonitoring();
            this.mNumTasksSeen++;
            this.mNumTasksSinceLastIdle++;
        }

        @Override // android.os.MessageQueue.IdleHandler
        public final boolean queueIdle() {
            long jElapsedRealtimeMillis = TimeUtils.elapsedRealtimeMillis();
            if (this.mLastIdleStartedAt == 0) {
                this.mLastIdleStartedAt = jElapsedRealtimeMillis;
            }
            long j16 = jElapsedRealtimeMillis - this.mLastIdleStartedAt;
            this.mNumIdlesSeen++;
            TraceEvent.begin(IDLE_EVENT_NAME, this.mNumTasksSinceLastIdle + " tasks since last idle.");
            if (j16 > MIN_INTERESTING_BURST_DURATION_MILLIS) {
                traceAndLog(3, this.mNumTasksSeen + " tasks and " + this.mNumIdlesSeen + " idles processed so far, " + this.mNumTasksSinceLastIdle + " tasks bursted and " + j16 + "ms elapsed since last idle");
            }
            this.mLastIdleStartedAt = jElapsedRealtimeMillis;
            this.mNumTasksSinceLastIdle = 0;
            return true;
        }

        private IdleTracingLooperMonitor() {
        }
    }

    public static final class LooperMonitorHolder {
        private static final BasicLooperMonitor sInstance;

        static {
            sInstance = CommandLine.getInstance().hasSwitch(BaseSwitches.ENABLE_IDLE_TRACING) ? new IdleTracingLooperMonitor() : new BasicLooperMonitor();
        }

        private LooperMonitorHolder() {
        }
    }

    public interface Natives {
        void addViewDump(int i16, int i17, boolean z16, boolean z17, String str, String str2, long j16);

        void begin(String str, String str2);

        void beginToplevel(String str);

        void beginWithIntArg(String str, int i16);

        void end(String str, String str2, long j16);

        void endToplevel(String str);

        void finishAsync(String str, long j16);

        void initViewHierarchyDump(long j16, Object obj);

        void instant(String str, String str2);

        void instantAndroidIPC(String str, long j16);

        void instantAndroidToolbar(int i16, int i17, int i18);

        void registerEnabledObserver();

        long startActivityDump(String str, long j16);

        void startAsync(String str, long j16);

        boolean viewHierarchyDumpEnabled();

        void webViewStartupStage1(long j16, long j17);

        void webViewStartupStage2(long j16, long j17, boolean z16);

        void webViewStartupTotalFactoryInit(long j16, long j17);
    }

    public static final class ViewHierarchyDumper implements MessageQueue.IdleHandler {
        private static final String EVENT_NAME = "TraceEvent.ViewHierarchyDumper";
        private static final long MIN_VIEW_DUMP_INTERVAL_MILLIS = 1000;
        private static boolean sEnabled;
        private static ViewHierarchyDumper sInstance;
        private long mLastDumpTs;

        private ViewHierarchyDumper() {
        }

        private static void disable() {
            ThreadUtils.assertOnUiThread();
            if (sEnabled) {
                Looper.myQueue().removeIdleHandler(sInstance);
                sEnabled = false;
            }
        }

        public static void dumpView(ActivityInfo activityInfo, int i16, View view) {
            ThreadUtils.assertOnUiThread();
            int id6 = view.getId();
            activityInfo.mViews.add(new ViewInfo(id6, i16, view.isShown(), view.isDirty(), view.getClass().getSimpleName(), view.getResources()));
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i17 = 0; i17 < viewGroup.getChildCount(); i17++) {
                    dumpView(activityInfo, id6, viewGroup.getChildAt(i17));
                }
            }
        }

        private static void enable() {
            ThreadUtils.assertOnUiThread();
            if (sEnabled) {
                return;
            }
            Looper.myQueue().addIdleHandler(sInstance);
            sEnabled = true;
        }

        public static /* synthetic */ void lambda$updateEnabledState$0() {
            if (TraceEventJni.get().viewHierarchyDumpEnabled()) {
                if (sInstance == null) {
                    sInstance = new ViewHierarchyDumper();
                }
                enable();
            } else if (sInstance != null) {
                disable();
            }
        }

        public static void updateEnabledState() {
            PostTask.runOrPostTask(7, new TraceEvent$ViewHierarchyDumper$$a());
        }

        @Override // android.os.MessageQueue.IdleHandler
        public final boolean queueIdle() {
            long jElapsedRealtimeMillis = TimeUtils.elapsedRealtimeMillis();
            long j16 = this.mLastDumpTs;
            if (j16 != 0 && jElapsedRealtimeMillis - j16 <= 1000) {
                return true;
            }
            this.mLastDumpTs = jElapsedRealtimeMillis;
            TraceEvent.snapshotViewHierarchy();
            return true;
        }
    }

    public static class ViewInfo {
        private String mClassName;
        private int mId;
        private boolean mIsDirty;
        private boolean mIsShown;
        private int mParentId;
        private Resources mRes;

        public ViewInfo(int i16, int i17, boolean z16, boolean z17, String str, Resources resources) {
            this.mId = i16;
            this.mParentId = i17;
            this.mIsShown = z16;
            this.mIsDirty = z17;
            this.mClassName = str;
            this.mRes = resources;
        }
    }

    private TraceEvent(String str, String str2) {
        this.mName = str;
        begin(str, str2);
    }

    public static void begin(String str) {
        begin(str, (String) null);
    }

    public static void dumpViewHierarchy(long j16, Object obj) {
        String resourceName;
        if (ApplicationStatus.isInitialized()) {
            Iterator it = ((ArrayList) obj).iterator();
            while (it.hasNext()) {
                ActivityInfo activityInfo = (ActivityInfo) it.next();
                long jStartActivityDump = TraceEventJni.get().startActivityDump(activityInfo.mActivityName, j16);
                Iterator<ViewInfo> it5 = activityInfo.mViews.iterator();
                while (it5.hasNext()) {
                    ViewInfo next = it5.next();
                    try {
                        resourceName = next.mRes != null ? (next.mId == 0 || next.mId == -1) ? "__no_id__" : next.mRes.getResourceName(next.mId) : "__no_resources__";
                    } catch (Resources.NotFoundException unused) {
                        resourceName = "__name_not_found__";
                    }
                    TraceEventJni.get().addViewDump(next.mId, next.mParentId, next.mIsShown, next.mIsDirty, next.mClassName, resourceName, jStartActivityDump);
                }
            }
        }
    }

    public static boolean enabled() {
        return sEnabled;
    }

    public static void end(String str) {
        end(str, null);
    }

    public static boolean eventNameFilteringEnabled() {
        return sEventNameFilteringEnabled;
    }

    public static void finishAsync(String str, long j16) {
        EarlyTraceEvent.finishAsync(str, j16);
        if (sEnabled) {
            TraceEventJni.get().finishAsync(str, j16);
        }
    }

    public static void instant(String str) {
        if (sEnabled) {
            TraceEventJni.get().instant(str, null);
        }
    }

    public static void instantAndroidIPC(String str, long j16) {
        if (sEnabled) {
            TraceEventJni.get().instantAndroidIPC(str, j16);
        }
    }

    public static void instantAndroidToolbar(int i16, int i17, int i18) {
        if (sEnabled) {
            TraceEventJni.get().instantAndroidToolbar(i16, i17, i18);
        }
    }

    public static /* synthetic */ void lambda$snapshotViewHierarchy$0(long j16, ArrayList arrayList) {
        TraceEventJni.get().initViewHierarchyDump(j16, arrayList);
    }

    public static void maybeEnableEarlyTracing(boolean z16) {
        if (z16) {
            EarlyTraceEvent.maybeEnableInBrowserProcess();
        }
        if (EarlyTraceEvent.enabled()) {
            ThreadUtils.getUiThreadLooper().setMessageLogging(LooperMonitorHolder.sInstance);
        }
    }

    public static void onNativeTracingReady() {
        TraceEventJni.get().registerEnabledObserver();
    }

    public static void onUiThreadReady() {
        sUiThreadReady = true;
        if (sEnabled) {
            ViewHierarchyDumper.updateEnabledState();
        }
    }

    public static TraceEvent scoped(String str, String str2) {
        if (EarlyTraceEvent.enabled() || enabled()) {
            return new TraceEvent(str, str2);
        }
        return null;
    }

    public static void setEnabled(boolean z16) {
        if (z16) {
            EarlyTraceEvent.disable();
        }
        if (sEnabled != z16) {
            sEnabled = z16;
            ThreadUtils.getUiThreadLooper().setMessageLogging(z16 ? LooperMonitorHolder.sInstance : null);
        }
        if (sUiThreadReady) {
            ViewHierarchyDumper.updateEnabledState();
        }
    }

    public static void setEventNameFilteringEnabled(boolean z16) {
        sEventNameFilteringEnabled = z16;
    }

    public static void snapshotViewHierarchy() {
        if (sEnabled && TraceEventJni.get().viewHierarchyDumpEnabled()) {
            begin("instantAndroidViewHierarchy");
            final ArrayList<ActivityInfo> arrayListSnapshotViewHierarchyState = snapshotViewHierarchyState();
            if (arrayListSnapshotViewHierarchyState.isEmpty()) {
                end("instantAndroidViewHierarchy");
                return;
            }
            final long jHashCode = arrayListSnapshotViewHierarchyState.hashCode();
            PostTask.postTask(0, new Runnable() { // from class: org.chromium.base.TraceEvent$$a
                @Override // java.lang.Runnable
                public final void run() {
                    TraceEvent.lambda$snapshotViewHierarchy$0(jHashCode, arrayListSnapshotViewHierarchyState);
                }
            });
            end("instantAndroidViewHierarchy", null, jHashCode);
        }
    }

    public static ArrayList<ActivityInfo> snapshotViewHierarchyState() {
        if (!ApplicationStatus.isInitialized()) {
            return new ArrayList<>();
        }
        ArrayList<ActivityInfo> arrayList = new ArrayList<>(2);
        for (Activity activity : ApplicationStatus.getRunningActivities()) {
            arrayList.add(new ActivityInfo(activity.getClass().getName()));
            ViewHierarchyDumper.dumpView(arrayList.get(arrayList.size() - 1), 0, activity.getWindow().getDecorView().getRootView());
        }
        return arrayList;
    }

    public static void startAsync(String str, long j16) {
        EarlyTraceEvent.startAsync(str, j16);
        if (sEnabled) {
            TraceEventJni.get().startAsync(str, j16);
        }
    }

    public static void webViewStartupStage1(long j16, long j17) {
        if (sEnabled) {
            TraceEventJni.get().webViewStartupStage1(j16, j17);
        }
    }

    public static void webViewStartupStage2(long j16, long j17, boolean z16) {
        if (sEnabled) {
            TraceEventJni.get().webViewStartupStage2(j16, j17, z16);
        }
    }

    public static void webViewStartupTotalFactoryInit(long j16, long j17) {
        if (sEnabled) {
            TraceEventJni.get().webViewStartupTotalFactoryInit(j16, j17);
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        end(this.mName);
    }

    public static void begin(String str, String str2) {
        EarlyTraceEvent.begin(str, false);
        if (sEnabled) {
            TraceEventJni.get().begin(str, str2);
        }
    }

    public static void end(String str, String str2) {
        end(str, str2, 0L);
    }

    public static void instant(String str, String str2) {
        if (sEnabled) {
            TraceEventJni.get().instant(str, str2);
        }
    }

    public static void end(String str, String str2, long j16) {
        EarlyTraceEvent.end(str, false);
        if (sEnabled) {
            TraceEventJni.get().end(str, str2, j16);
        }
    }

    public static TraceEvent scoped(String str, int i16) {
        if (EarlyTraceEvent.enabled() || enabled()) {
            return new TraceEvent(str, i16);
        }
        return null;
    }

    private TraceEvent(String str, int i16) {
        this.mName = str;
        begin(str, i16);
    }

    public static void begin(String str, int i16) {
        EarlyTraceEvent.begin(str, false);
        if (sEnabled) {
            TraceEventJni.get().beginWithIntArg(str, i16);
        }
    }

    public static TraceEvent scoped(String str) {
        return scoped(str, (String) null);
    }
}
