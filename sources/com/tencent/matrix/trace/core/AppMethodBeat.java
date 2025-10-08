package com.tencent.matrix.trace.core;

import android.app.Activity;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import com.tencent.matrix.lifecycle.owners.f0;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import ni.b;
import ni.c;
import ni.e;
import ni.f;
import ni.k;
import qi.a;
import qi.d;
import ri.e0;
import vi.g;
import vi.j;

/* loaded from: classes11.dex */
public class AppMethodBeat {
    public static final int METHOD_ID_DISPATCH = 1048574;
    private static final int METHOD_ID_MAX = 1048575;
    private static final int STATUS_DEFAULT = Integer.MAX_VALUE;
    private static final int STATUS_EXPIRED_START = -2;
    private static final int STATUS_OUT_RELEASE = -3;
    private static final int STATUS_READY = 1;
    private static final int STATUS_STARTED = 2;
    private static final int STATUS_STOPPED = -1;
    private static final String TAG = "Matrix.AppMethodBeat";
    public static boolean isDev;
    private static e sIndexRecordHead;
    public static f sMethodEnterListener;
    private static Runnable sUpdateDiffTimeRunnable;
    private static AppMethodBeat sInstance = new AppMethodBeat();
    private static volatile int status = Integer.MAX_VALUE;
    private static final Object statusLock = new Object();
    private static long[] sBuffer = new long[1000000];
    private static int sIndex = 0;
    private static int sLastIndex = -1;
    private static boolean assertIn = false;
    private static volatile long sCurrentDiffTime = SystemClock.uptimeMillis();
    private static volatile long sDiffTime = sCurrentDiffTime;
    private static long sMainThreadId = Looper.getMainLooper().getThread().getId();
    private static HandlerThread sTimerUpdateThread = g.c("matrix_time_update_thread", 3);
    private static Handler sHandler = new Handler(sTimerUpdateThread.getLooper());
    private static Set<String> sFocusActivitySet = new HashSet();
    private static final HashSet<a> listeners = new HashSet<>();
    private static final Object updateTimeLock = new Object();
    private static volatile boolean isPauseUpdateTime = false;
    private static Runnable checkStartExpiredRunnable = null;
    private static d looperMonitorListener = new ni.a();
    private static Runnable realReleaseRunnable = new b();

    static {
        g.a().postDelayed(realReleaseRunnable, 10000L);
        sUpdateDiffTimeRunnable = new c();
        sIndexRecordHead = null;
    }

    public static void at(Activity activity, boolean z16) {
        String name = activity.getClass().getName();
        if (!z16) {
            if (sFocusActivitySet.remove(name)) {
                j.c(TAG, "[at] visibleScene[%s] has %s focus!", getVisibleScene(), "detach");
            }
        } else if (sFocusActivitySet.add(name)) {
            HashSet<a> hashSet = listeners;
            synchronized (hashSet) {
                Iterator<a> it = hashSet.iterator();
                while (it.hasNext()) {
                    ((e0) it.next()).i(activity);
                }
            }
            j.c(TAG, "[at] visibleScene[%s] has %s focus!", getVisibleScene(), "attach");
        }
    }

    private static void checkPileup(int i16) {
        e eVar = sIndexRecordHead;
        while (eVar != null) {
            int i17 = eVar.f311516a;
            if (i17 != i16 && (i17 != -1 || sLastIndex != 999999)) {
                return;
            }
            eVar.f311518c = false;
            j.f(TAG, "[checkPileup] %s", eVar.toString());
            eVar = eVar.f311517b;
            sIndexRecordHead = eVar;
        }
    }

    public static void dispatchBegin() {
        sCurrentDiffTime = SystemClock.uptimeMillis() - sDiffTime;
        isPauseUpdateTime = false;
        Object obj = updateTimeLock;
        synchronized (obj) {
            obj.notify();
        }
    }

    public static void dispatchEnd() {
        isPauseUpdateTime = true;
    }

    public static long getDiffTime() {
        return sDiffTime;
    }

    public static AppMethodBeat getInstance() {
        return sInstance;
    }

    public static String getVisibleScene() {
        String str = f0.f34132a;
        return f0.f34153v;
    }

    public static void i(int i16) {
        if (status > -1 && i16 < METHOD_ID_MAX) {
            if (status == Integer.MAX_VALUE) {
                synchronized (statusLock) {
                    if (status == Integer.MAX_VALUE) {
                        realExecute();
                        status = 1;
                    }
                }
            }
            if (Thread.currentThread().getId() != sMainThreadId || assertIn) {
                return;
            }
            assertIn = true;
            int i17 = sIndex;
            if (i17 < 1000000) {
                mergeData(i16, i17, true);
            } else {
                sIndex = 0;
                mergeData(i16, 0, true);
            }
            sIndex++;
            assertIn = false;
        }
    }

    public static boolean isRealTrace() {
        return status >= 1;
    }

    private static void mergeData(int i16, int i17, boolean z16) {
        if (i16 == 1048574) {
            sCurrentDiffTime = SystemClock.uptimeMillis() - sDiffTime;
        }
        try {
            sBuffer[i17] = (z16 ? Long.MIN_VALUE : 0L) | (i16 << 43) | (sCurrentDiffTime & 8796093022207L);
            checkPileup(i17);
            sLastIndex = i17;
        } catch (Throwable th6) {
            j.b(TAG, th6.getMessage(), new Object[0]);
        }
    }

    public static void o(int i16) {
        if (status > -1 && i16 < METHOD_ID_MAX && Thread.currentThread().getId() == sMainThreadId) {
            int i17 = sIndex;
            if (i17 < 1000000) {
                mergeData(i16, i17, false);
            } else {
                sIndex = 0;
                mergeData(i16, 0, false);
            }
            sIndex++;
        }
    }

    private static void realExecute() throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException {
        j.c(TAG, "[realExecute] timestamp:%s", Long.valueOf(System.currentTimeMillis()));
        sCurrentDiffTime = SystemClock.uptimeMillis() - sDiffTime;
        sHandler.removeCallbacksAndMessages(null);
        sHandler.postDelayed(sUpdateDiffTimeRunnable, 5L);
        Handler handler = sHandler;
        ni.d dVar = new ni.d();
        checkStartExpiredRunnable = dVar;
        handler.postDelayed(dVar, 10000L);
        e eVar = oi.c.f319936c;
        try {
            oi.c.f319934a = SystemClock.uptimeMillis();
            oi.c.f319937d = getInstance().maskIndex("ApplicationCreateBeginMethodIndex");
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Field declaredField = cls.getDeclaredField("sCurrentActivityThread");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(cls);
            Field declaredField2 = cls.getDeclaredField("mH");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            Class<? super Object> superclass = obj2.getClass().getSuperclass();
            if (superclass != null) {
                Field declaredField3 = superclass.getDeclaredField("mCallback");
                declaredField3.setAccessible(true);
                declaredField3.set(obj2, new oi.a((Handler.Callback) declaredField3.get(obj2)));
            }
            j.c("Matrix.ActivityThreadHacker", "hook system handler completed. start:%s SDK_INT:%s", Long.valueOf(oi.c.f319934a), Integer.valueOf(Build.VERSION.SDK_INT));
        } catch (Exception e16) {
            j.b("Matrix.ActivityThreadHacker", "hook system handler err! %s", e16.getCause().toString());
        }
        d dVar2 = looperMonitorListener;
        k kVar = k.f311530q;
        synchronized (kVar.f311537i) {
            ((HashMap) kVar.f311537i).put(dVar2, new ni.g(dVar2));
        }
    }

    public static void realRelease() {
        synchronized (statusLock) {
            if (status == Integer.MAX_VALUE || status <= 1) {
                j.c(TAG, "[realRelease] timestamp:%s", Long.valueOf(System.currentTimeMillis()));
                sHandler.removeCallbacksAndMessages(null);
                k.d(looperMonitorListener);
                sTimerUpdateThread.quit();
                sBuffer = null;
                status = -3;
            }
        }
    }

    public void addListener(a aVar) {
        HashSet<a> hashSet = listeners;
        synchronized (hashSet) {
            hashSet.add(aVar);
        }
    }

    public long[] copyData(e eVar) {
        return copyData(eVar, new e(sIndex - 1));
    }

    public void forceStop() {
        synchronized (statusLock) {
            status = -1;
        }
    }

    public boolean isAlive() {
        return status >= 2;
    }

    public e maskIndex(String str) {
        e eVar = sIndexRecordHead;
        if (eVar == null) {
            e eVar2 = new e(sIndex - 1);
            sIndexRecordHead = eVar2;
            eVar2.f311519d = str;
            return eVar2;
        }
        e eVar3 = new e(sIndex - 1);
        eVar3.f311519d = str;
        e eVar4 = null;
        while (eVar != null) {
            if (eVar3.f311516a <= eVar.f311516a) {
                if (eVar4 == null) {
                    e eVar5 = sIndexRecordHead;
                    sIndexRecordHead = eVar3;
                    eVar3.f311517b = eVar5;
                } else {
                    e eVar6 = eVar4.f311517b;
                    eVar4.f311517b = eVar3;
                    eVar3.f311517b = eVar6;
                }
                return eVar3;
            }
            e eVar7 = eVar;
            eVar = eVar.f311517b;
            eVar4 = eVar7;
        }
        eVar4.f311517b = eVar3;
        return eVar3;
    }

    public void onStart() {
        synchronized (statusLock) {
            if (status >= 2 || status < -2) {
                j.f(TAG, "[onStart] current status:%s", Integer.valueOf(status));
            } else {
                sHandler.removeCallbacks(checkStartExpiredRunnable);
                g.a().removeCallbacks(realReleaseRunnable);
                if (sBuffer == null) {
                    throw new RuntimeException("Matrix.AppMethodBeat sBuffer == null");
                }
                j.c(TAG, "[onStart] preStatus:%s", Integer.valueOf(status), si.f.c());
                status = 2;
            }
        }
    }

    public void onStop() {
        synchronized (statusLock) {
            if (status == 2) {
                j.c(TAG, "[onStop] %s", si.f.c());
                status = -1;
            } else {
                j.f(TAG, "[onStop] current status:%s", Integer.valueOf(status));
            }
        }
    }

    public void printIndexRecord() {
        StringBuilder sb6 = new StringBuilder(" \n");
        for (e eVar = sIndexRecordHead; eVar != null; eVar = eVar.f311517b) {
            sb6.append(eVar);
            sb6.append("\n");
        }
        j.c(TAG, "[printIndexRecord] %s", sb6.toString());
    }

    public void removeListener(a aVar) {
        HashSet<a> hashSet = listeners;
        synchronized (hashSet) {
            hashSet.remove(aVar);
        }
    }

    private long[] copyData(e eVar, e eVar2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long[] jArr = new long[0];
        try {
            boolean z16 = eVar.f311518c;
            int i16 = eVar.f311516a;
            if (z16) {
                boolean z17 = eVar2.f311518c;
                int i17 = eVar2.f311516a;
                if (z17) {
                    int iMax = Math.max(0, i16);
                    int iMax2 = Math.max(0, i17);
                    if (iMax2 > iMax) {
                        int i18 = (iMax2 - iMax) + 1;
                        jArr = new long[i18];
                        System.arraycopy(sBuffer, iMax, jArr, 0, i18);
                    } else if (iMax2 < iMax) {
                        int i19 = iMax2 + 1;
                        long[] jArr2 = sBuffer;
                        jArr = new long[(jArr2.length - iMax) + i19];
                        System.arraycopy(jArr2, iMax, jArr, 0, jArr2.length - iMax);
                        long[] jArr3 = sBuffer;
                        System.arraycopy(jArr3, 0, jArr, jArr3.length - iMax, i19);
                    }
                    j.c(TAG, "[copyData] [%s:%s] length:%s cost:%sms", Integer.valueOf(Math.max(0, i16)), Integer.valueOf(i17), Integer.valueOf(jArr.length), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    return jArr;
                }
            }
            j.c(TAG, "[copyData] [%s:%s] length:%s cost:%sms", Integer.valueOf(Math.max(0, i16)), Integer.valueOf(eVar2.f311516a), 0, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            return jArr;
        } catch (Throwable th6) {
            try {
                j.b(TAG, th6.toString(), new Object[0]);
                return jArr;
            } finally {
                j.c(TAG, "[copyData] [%s:%s] length:%s cost:%sms", Integer.valueOf(Math.max(0, eVar.f311516a)), Integer.valueOf(eVar2.f311516a), Integer.valueOf(jArr.length), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            }
        }
    }
}
