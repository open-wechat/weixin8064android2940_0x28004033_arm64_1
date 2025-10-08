package com.tencent.mm.plugin.performance.watchdogs;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;
import c70.q3;
import c70.v2;
import com.tencent.mars.smc.IDKey;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentSkipListSet;
import org.json.JSONObject;
import tq4.lf;

/* loaded from: classes11.dex */
public class ThreadWatchDog implements Application.ActivityLifecycleCallbacks, q3 {
    private static final int COLD_THREAD = 101;
    private static final ThreadWatchDog DOG = new ThreadWatchDog();
    private static final int HOOK_ID_KEY = 1571;
    public static final int HOOK_THRESHOLD = 20;
    private static final int LIMIT_THREAD_COUNT_150 = 150;
    private static final int LIMIT_THREAD_COUNT_200 = 200;
    private static final int LIMIT_THREAD_COUNT_300 = 300;
    private static final int OVER_300 = 2;
    private static final int OVER_500 = 1;
    private static final int OVER_500_WHITE_THREAD = 3;
    private static final int OVER_INC_50 = 4;
    protected static final int REPORT_ID = 960;
    private static final int REPORT_KV_ID = 16470;
    private static final int SAMPLING_DAILY = 100;
    private static final String TAG = "MicroMsg.ThreadWatchDog";
    private static volatile int TOP_THREAD_COUNT = 500;
    private boolean enableTriggerPthreadHook;
    private boolean isSensitiveMode;
    private volatile StringBuilder mContent;
    private v2 mExtraInfoFactory;
    private int mLastReportedThreadCount;
    private long mLastWangTime;
    private volatile boolean mShouldPreventThrow;
    private volatile int mProcessThreadCount = 0;
    private volatile int mJavaThreadCount = 0;
    private volatile int mLastProcessThreadCount = 0;
    private volatile int mLastJavaThreadCount = 0;
    private final Collection<String> mScenes = new ConcurrentSkipListSet();

    private ThreadWatchDog() {
        com.tencent.mm.matrix.dice.c cVar = com.tencent.mm.matrix.dice.c.f64698f;
        cVar.c(new b1(this));
        cVar.c(new c1(this));
    }

    private void dumpThreadCountAndReportAsync(String str) {
        ((rd5.t0) rd5.t0.f344539d).p(new d1(this));
    }

    public static void dumpThreadCountBg() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        int iB = a1.b();
        Collection collectionA = a1.a();
        Iterator it = collectionA.iterator();
        int iA = 0;
        while (it.hasNext()) {
            iA += ((y0) it.next()).a();
        }
        dumpThreadCountInfo("bg", SystemClock.uptimeMillis() - jUptimeMillis, iA, iB, collectionA.toString());
    }

    public static void dumpThreadCountInfo(String str, long j16, int i16, int i17, String str2) {
        m2.s(TAG, "[dumpAsync][From:%s][Cost:%s][%s:%s]:%s", str, Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(i17), str2);
    }

    private void enablePthreadHook(List<String> list) {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        boolean z16 = lf.f366630k || v9.f182561c || vs4.c.a() || this.enableTriggerPthreadHook;
        m2.j(TAG, "enable auto trigger? %s", Boolean.valueOf(z16));
        if (z16) {
            if (list.isEmpty()) {
                m2.s(TAG, "threadNames is empty, just return", null);
                return;
            }
            StringBuilder sb6 = new StringBuilder();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                String strReplace = it.next().replace("[", "\\[").replace("]", "\\]").replace("?", ".*");
                if (strReplace.length() > 1 && strReplace.endsWith("J")) {
                    strReplace = strReplace.substring(0, strReplace.length() - 1);
                }
                sb6.append(strReplace);
                sb6.append(";");
            }
            ke3.a.INSTANCE.c("<cmd><diagnostic><PthreadHook\n enable='1' process='" + processCmd() + "' duration='1' hook='.*\\.so$' thread='" + sb6.toString() + "'/></diagnostic></cmd>");
            ArrayList arrayList = new ArrayList();
            IDKey iDKey = new IDKey(HOOK_ID_KEY, 11, 1);
            IDKey iDKey2 = new IDKey(HOOK_ID_KEY, getWatchDogTriggerProcessKey(), 1);
            arrayList.add(iDKey);
            arrayList.add(iDKey2);
            ql3.f.INSTANCE.b(arrayList, false);
        }
    }

    public static synchronized ThreadWatchDog getDog() {
        return DOG;
    }

    private int getWatchDogTriggerProcessKey() {
        if (a3.q()) {
            return 60;
        }
        if (a3.m()) {
            return 61;
        }
        return (a3.v() || a3.u()) ? 62 : -1;
    }

    private boolean isCheck() {
        if (SystemClock.uptimeMillis() - this.mLastWangTime < 10000) {
            return false;
        }
        this.mLastWangTime = SystemClock.uptimeMillis();
        return true;
    }

    private static /* synthetic */ boolean lambda$samplingColdThreads$0(List list, z0 z0Var) {
        return !list.contains(Integer.valueOf((int) z0Var.f144364b));
    }

    private String map2Json(Map<String, String> map) {
        try {
            return new JSONObject(map).toString().replace(",", ";");
        } catch (Throwable th6) {
            m2.n(TAG, th6, "", new Object[0]);
            return "";
        }
    }

    private void onOverInc() {
        if (this.mContent == null) {
            this.mContent = new StringBuilder(a1.c().toString());
        }
        String str = String.format("ThreadInc[%s:%s->%s:%s]: %s", Integer.valueOf(this.mLastJavaThreadCount), Integer.valueOf(this.mLastProcessThreadCount), Integer.valueOf(this.mJavaThreadCount), Integer.valueOf(this.mProcessThreadCount), this.mContent.toString());
        String strA = je3.d.a(this.mScenes.toArray());
        m2.j(TAG, "ThreadInc[%s:%s->%s:%s] passedScenes:%s", Integer.valueOf(this.mLastJavaThreadCount), Integer.valueOf(this.mLastProcessThreadCount), Integer.valueOf(this.mJavaThreadCount), Integer.valueOf(this.mProcessThreadCount), strA);
        ql3.f.INSTANCE.c(REPORT_KV_ID, str, 4, Integer.valueOf(this.mJavaThreadCount), Integer.valueOf(this.mProcessThreadCount), "", "", "", "", "", "", "", "", "", com.tencent.mm.app.z.f51272c, strA, com.tencent.mm.sdk.platformtools.z.f182620e);
    }

    /* JADX WARN: Removed duplicated region for block: B:186:0x01c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean onOverThread(int r20, int r21, int r22, java.lang.StringBuilder r23) {
        /*
            Method dump skipped, instructions count: 479
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.performance.watchdogs.ThreadWatchDog.onOverThread(int, int, int, java.lang.StringBuilder):boolean");
    }

    private final String processCmd() {
        return a3.q() ? "mm" : a3.m() ? "appbrand" : a3.v() ? "tools" : FlattProperty.PROC_ALL;
    }

    public String report() {
        int i16 = a3.q() ? 100 : a3.v() ? 120 : a3.m() ? 140 : -1;
        if (i16 == -1) {
            return null;
        }
        this.mContent = null;
        try {
            if (this.mProcessThreadCount > TOP_THREAD_COUNT) {
                this.mContent = new StringBuilder();
                this.mShouldPreventThrow = onOverThread(1, this.mJavaThreadCount, this.mProcessThreadCount, this.mContent);
                ql3.f.INSTANCE.idkeyStat(960L, i16 + 1, 1L, true);
            } else if (this.mProcessThreadCount > 300) {
                ql3.f.INSTANCE.idkeyStat(960L, i16, 1L, true);
                if (this.mProcessThreadCount - this.mLastReportedThreadCount >= 50) {
                    this.mLastReportedThreadCount = this.mProcessThreadCount;
                    onOverThread(2, this.mJavaThreadCount, this.mProcessThreadCount, this.mContent);
                }
            } else if (this.mProcessThreadCount > 200) {
                ql3.f.INSTANCE.idkeyStat(960L, i16 + 2, 1L, true);
            } else if (this.mProcessThreadCount > 150) {
                ql3.f.INSTANCE.idkeyStat(960L, i16 + 3, 1L, true);
            } else {
                ql3.f.INSTANCE.idkeyStat(960L, i16 + 8, 1L, true);
            }
            if (this.mJavaThreadCount > TOP_THREAD_COUNT) {
                ql3.f.INSTANCE.idkeyStat(960L, i16 + 4, 1L, true);
            } else if (this.mJavaThreadCount > 300) {
                ql3.f.INSTANCE.idkeyStat(960L, i16 + 5, 1L, true);
            } else if (this.mJavaThreadCount > 200) {
                ql3.f.INSTANCE.idkeyStat(960L, i16 + 6, 1L, true);
            } else if (this.mJavaThreadCount > 150) {
                ql3.f.INSTANCE.idkeyStat(960L, i16 + 7, 1L, true);
            } else {
                ql3.f.INSTANCE.idkeyStat(960L, i16 + 9, 1L, true);
            }
            iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
            iw1.d0 d0Var = iw1.d0.clicfg_thread_watchdog_enable_inc_report_threshold;
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            int iSa = ((oy1.e) e0Var).sa(d0Var, vs4.c.a() ? 30 : Integer.MAX_VALUE);
            if (this.mLastProcessThreadCount >= 200 && this.mProcessThreadCount - this.mLastProcessThreadCount >= iSa) {
                onOverInc();
            }
        } catch (Throwable th6) {
            m2.n(TAG, th6, "", new Object[0]);
        }
        if (this.mContent == null) {
            return null;
        }
        return this.mContent.toString();
    }

    private static boolean samplingThread(int i16, long j16, int i17, int i18, List<y0> list, Collection<String> collection) {
        if (i18 <= 0) {
            return false;
        }
        y0[] y0VarArr = new y0[3];
        int i19 = 0;
        for (y0 y0Var : list) {
            y0VarArr[i19] = y0Var;
            if (g1.a(y0Var.f144346a)) {
                return false;
            }
            i19++;
            if (i19 >= 3) {
                break;
            }
        }
        long j17 = j16 / 60000;
        list.toString();
        m2.j(TAG, "trigger Over DailySampling: duration=" + j17 + ", javaThreadCount=" + i17 + ", processThreadCount=" + i18 + ", passed scenes: " + je3.d.a(collection.toArray()), null);
        JSONObject json = toJson(list, null);
        if (json != null) {
            json.toString().replace(",", ";");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("durationMin", Long.valueOf(j17));
        linkedHashMap.put("appPrcFg", Integer.valueOf(!ProcessExplicitBackgroundOwner.INSTANCE.isBackground() ? 1 : 0));
        linkedHashMap.put("appExpFg", Integer.valueOf(!AppExplicitBackgroundOwner.INSTANCE.isBackground() ? 1 : 0));
        int i26 = com.tencent.mm.feature.performance.api.a.f63578o0;
        wi.e.a(linkedHashMap);
        int i27 = com.tencent.mm.feature.performance.api.a.f63578o0;
        return false;
    }

    private static JSONObject toJson(List<y0> list, Map<String, Object> map) {
        try {
            JSONObject jSONObject = map == null ? new JSONObject() : new JSONObject(map);
            for (y0 y0Var : list) {
                jSONObject.put(y0Var.f144346a, y0Var.a());
            }
            return jSONObject;
        } catch (Throwable th6) {
            m2.n(TAG, th6, "", new Object[0]);
            return null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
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
        String simpleName = activity.getClass().getSimpleName();
        this.mScenes.add(simpleName);
        if (isCheck()) {
            wang();
            dumpThreadCountAndReportAsync(simpleName);
        }
    }

    public boolean sampling(long j16) {
        int i16 = com.tencent.mm.feature.performance.api.a.f63578o0;
        return false;
    }

    public boolean samplingColdThreads(long j16, List<Integer> list) {
        int i16 = com.tencent.mm.feature.performance.api.a.f63578o0;
        return false;
    }

    @Override // c70.q3
    public void setExtraInfoFactory(v2 v2Var) {
        this.mExtraInfoFactory = v2Var;
    }

    public void wang() {
        if (this.mProcessThreadCount > TOP_THREAD_COUNT) {
            if (this.mShouldPreventThrow) {
                m2.j(TAG, "prevent throw Exception", null);
                TOP_THREAD_COUNT += 1024;
                return;
            }
            StringBuilder sb6 = new StringBuilder(TAG);
            Object[] objArr = new Object[3];
            objArr[0] = Integer.valueOf(this.mJavaThreadCount);
            objArr[1] = Integer.valueOf(this.mProcessThreadCount);
            objArr[2] = this.mContent == null ? "null" : this.mContent.toString();
            sb6.append(String.format("\nThreadOver[%s:%s]: %s", objArr));
            throw new RuntimeException(sb6.toString());
        }
    }
}
