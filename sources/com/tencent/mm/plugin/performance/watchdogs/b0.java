package com.tencent.mm.plugin.performance.watchdogs;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import c70.b3;
import c70.s3;
import c70.w2;
import com.tencent.mars.smc.IDKey;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.autogen.events.MMTrimMemoryEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c9;
import com.tencent.mm.sdk.platformtools.d9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.tencent.tmassistantsdk.downloadservice.DownloadHelper;
import com.tencent.wcdb.core.Database;
import com.tencent.xweb.z2;
import dl.mj;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class b0 implements Application.ActivityLifecycleCallbacks, Runnable, b3, rh.a {
    public static final b0 A = new b0();

    /* renamed from: d */
    public int f144206d;

    /* renamed from: e */
    public int f144207e;

    /* renamed from: g */
    public volatile String f144209g;

    /* renamed from: r */
    public long f144217r;

    /* renamed from: s */
    public long f144218s;

    /* renamed from: t */
    public long f144219t;

    /* renamed from: w */
    public w2 f144222w;

    /* renamed from: z */
    public long f144225z;

    /* renamed from: f */
    public int f144208f = 0;

    /* renamed from: h */
    public final Set f144210h = new HashSet();

    /* renamed from: i */
    public boolean f144211i = true;

    /* renamed from: m */
    public volatile boolean f144212m = true;

    /* renamed from: n */
    public volatile boolean f144213n = false;

    /* renamed from: o */
    public final ActivityManager f144214o = (ActivityManager) a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);

    /* renamed from: p */
    public long f144215p = 524288000;

    /* renamed from: q */
    public long f144216q = 1258291;

    /* renamed from: u */
    public boolean f144220u = false;

    /* renamed from: v */
    public boolean f144221v = false;

    /* renamed from: x */
    public int f144223x = 0;

    /* renamed from: y */
    public long f144224y = 0;

    public b0() {
        if (a3.q()) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (vs4.c.a()) {
                r4.H("diagnostic_storage").C("KEY_ENABLE_HOOK_TOAST", true);
            }
        }
        com.tencent.matrix.lifecycle.owners.f0.f34155x.a(new c0(this));
        com.tencent.mm.matrix.dice.c.f64698f.c(new d0(this));
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        new IListener<MMTrimMemoryEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.performance.watchdogs.MemoryWatchDog$3
            {
                this.__eventId = 708811463;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public /* bridge */ /* synthetic */ boolean callback(IEvent iEvent) {
                return false;
            }
        }.alive();
        if (com.tencent.mm.sdk.platformtools.z.f182626k) {
            return;
        }
        je3.d.c();
    }

    @Override // rh.a
    public void a(int i16) {
    }

    @Override // rh.a
    public void b() {
        ((rd5.t0) rd5.t0.f344539d).q(new i0(this), "backgroundTrim");
    }

    public final boolean c(s3 s3Var) {
        boolean zG;
        com.tencent.mm.booter.s sVarB = com.tencent.mm.booter.s.b(a3.f181960a);
        if (sVarB != null && x8.m1(sVarB.a(".com.tencent.mm.debug.disable_memory_hook"), false)) {
            m2.e("MicroMsg.MemoryWatchDog", "disabled by assist", null);
            return false;
        }
        try {
            zG = pg.a.g(iw1.d0.clicfg_memory_hook_auto_trigger_sos, false);
        } catch (Throwable unused) {
            zG = false;
        }
        if (zG) {
            return false;
        }
        return this.f144220u || s3Var.f19892m > 2147483648L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1110:0x0ac2  */
    /* JADX WARN: Removed duplicated region for block: B:1111:0x0ac5  */
    /* JADX WARN: Removed duplicated region for block: B:1122:0x0b35  */
    /* JADX WARN: Removed duplicated region for block: B:1125:0x0b42  */
    /* JADX WARN: Removed duplicated region for block: B:1149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:605:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:606:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:630:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:631:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:649:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:650:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:653:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:654:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:666:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:667:0x01f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(boolean r68) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2887
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.performance.watchdogs.b0.d(boolean):void");
    }

    public final void e(s3 s3Var) {
        System.currentTimeMillis();
        for (ActivityManager.RunningServiceInfo runningServiceInfo : this.f144214o.getRunningServices(Integer.MAX_VALUE)) {
            if (runningServiceInfo.uid == Process.myUid() && runningServiceInfo.pid == Process.myPid()) {
                runningServiceInfo.service.getClassName();
                if (runningServiceInfo.foreground) {
                    ((ArrayList) s3Var.f19889j).add(runningServiceInfo.service.getClassName());
                }
            }
        }
        System.currentTimeMillis();
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x00a4 A[Catch: all -> 0x00ff, TryCatch #3 {all -> 0x00ff, blocks: (B:97:0x0020, B:99:0x0026, B:103:0x003a, B:111:0x004a, B:114:0x005b, B:121:0x0080, B:120:0x0077, B:133:0x00ac, B:140:0x00bc, B:142:0x00c4, B:143:0x00c9, B:122:0x0085, B:123:0x008c, B:124:0x008d, B:129:0x00a4, B:127:0x009a), top: B:164:0x0020 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(c70.s3 r19) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.performance.watchdogs.b0.f(c70.s3):void");
    }

    public s3 g() {
        return h(true, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:244:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0258 A[Catch: all -> 0x0267, TryCatch #5 {all -> 0x0267, blocks: (B:329:0x0252, B:331:0x0258, B:336:0x0262), top: B:434:0x0252 }] */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x03a7 A[Catch: all -> 0x03d7, TryCatch #4 {all -> 0x03d7, blocks: (B:395:0x0376, B:401:0x038b, B:402:0x039e, B:404:0x03a7, B:406:0x03b0, B:407:0x03b2, B:409:0x03c4, B:410:0x03d1), top: B:432:0x0376 }] */
    /* JADX WARN: Removed duplicated region for block: B:418:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x040e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public c70.s3 h(boolean r22, int r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1049
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.performance.watchdogs.b0.h(boolean, int):c70.s3");
    }

    public final void i(s3 s3Var) {
        System.currentTimeMillis();
        Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
        Debug.getMemoryInfo(memoryInfo);
        s3Var.f19904y = memoryInfo.getTotalPss();
        s3Var.f19882c = memoryInfo.getMemoryStats();
        try {
            Integer num = (Integer) vi.c0.a(Debug.MemoryInfo.class, "dalvikSwappedOut", memoryInfo);
            String str = (String) s3Var.f19882c.get("summary.java-heap");
            Objects.requireNonNull(str);
            s3Var.f19882c.put("java-including-swap", Integer.toString(Integer.parseInt(str) + num.intValue()));
            Integer num2 = (Integer) vi.c0.a(Debug.MemoryInfo.class, "nativeSwappedOut", memoryInfo);
            String str2 = (String) s3Var.f19882c.get("summary.native-heap");
            Objects.requireNonNull(str2);
            s3Var.f19882c.put("native-including-swap", Integer.toString(Integer.parseInt(str2) + num2.intValue()));
            Integer num3 = (Integer) vi.c0.a(Debug.MemoryInfo.class, "otherSwappedOut", memoryInfo);
            String str3 = (String) s3Var.f19882c.get("summary.private-other");
            Objects.requireNonNull(str3);
            s3Var.f19882c.put("native-including-swap", Integer.toString(Integer.parseInt(str3) + num3.intValue()));
        } catch (Exception e16) {
            m2.n("MicroMsg.MemoryWatchDog", e16, "", new Object[0]);
        }
        int[] iArr = {Process.myPid()};
        ActivityManager activityManager = this.f144214o;
        Debug.MemoryInfo[] processMemoryInfo = activityManager.getProcessMemoryInfo(iArr);
        if (processMemoryInfo != null && processMemoryInfo.length == 1) {
            Debug.MemoryInfo memoryInfo2 = processMemoryInfo[0];
            s3Var.f19905z = memoryInfo2.getTotalPss();
            s3Var.f19882c.put("summary.graphics", memoryInfo2.getMemoryStat("summary.graphics"));
            s3Var.f19883d = memoryInfo2.getMemoryStats();
        }
        System.currentTimeMillis();
        if (a3.q()) {
            System.currentTimeMillis();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
            ArrayList arrayList = new ArrayList();
            for (int i16 = 0; i16 < runningAppProcesses.size(); i16++) {
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = runningAppProcesses.get(i16);
                String str4 = d9.f182035a;
                c9 c9Var = ga5.a.f236988a;
                if (Process.myUid() == runningAppProcessInfo.uid && !TextUtils.isEmpty(runningAppProcessInfo.processName) && runningAppProcessInfo.processName.startsWith("com.tencent.mm")) {
                    s3 s3Var2 = new s3();
                    s3Var2.f19880a = runningAppProcesses.get(i16).pid;
                    s3Var2.f19881b = runningAppProcesses.get(i16).processName;
                    arrayList.add(s3Var2);
                } else {
                    m2.e("MicroMsg.MemoryWatchDog", "info with uid [%s] & process name [%s] is not current app [%s][%s]", Integer.valueOf(runningAppProcesses.get(i16).uid), runningAppProcesses.get(i16).processName, Integer.valueOf(Process.myUid()), "com.tencent.mm");
                }
            }
            int size = arrayList.size();
            s3[] s3VarArr = new s3[size];
            arrayList.toArray(s3VarArr);
            int[] iArr2 = new int[size];
            for (int i17 = 0; i17 < size; i17++) {
                iArr2[i17] = s3VarArr[i17].f19880a;
            }
            Debug.MemoryInfo[] processMemoryInfo2 = activityManager.getProcessMemoryInfo(iArr2);
            if (processMemoryInfo2 != null) {
                String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                if (v9.f182561c) {
                    nh5.a.a(size, processMemoryInfo2.length);
                }
                int i18 = 0;
                for (int i19 = 0; i19 < Math.min(processMemoryInfo2.length, size); i19++) {
                    processMemoryInfo2[i19].getTotalPss();
                    s3VarArr[i19].f19904y = processMemoryInfo2[i19].getTotalPss();
                    i18 += s3VarArr[i19].f19904y;
                }
                s3Var.A = i18;
                s3Var.C = s3VarArr;
                s3Var.B = z2.h();
            } else {
                m2.e("MicroMsg.MemoryWatchDog", "pidMemInfoArray2 == null", null);
            }
            System.currentTimeMillis();
        }
    }

    public final void j(s3 s3Var) {
        w2 w2Var = this.f144222w;
        if (w2Var == null) {
            m2.e("MicroMsg.MemoryWatchDog", "mAppbrandExtraMemoryInfo == null", null);
            return;
        }
        s3Var.E = w2Var.extra();
        s3Var.F = this.f144222w.d();
        s3Var.G = this.f144222w.b();
        s3Var.H = this.f144222w.c();
        s3Var.I = this.f144222w.a();
    }

    public final String k() throws IOException {
        String line;
        StringBuilder sb6 = new StringBuilder(24);
        sb6.append("/proc/");
        sb6.append(Process.myPid());
        sb6.append("/status");
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(new File(sb6.toString())));
            do {
                try {
                    line = bufferedReader.readLine();
                    if (line == null) {
                        m2.s("MicroMsg.MemoryWatchDog", "[getVmSize] Wrong!", null);
                        bufferedReader.close();
                        return "";
                    }
                } finally {
                }
            } while (!line.startsWith("VmSize"));
            bufferedReader.close();
            return line;
        } catch (Exception unused) {
            return "";
        }
    }

    public void l(boolean z16) {
        this.f144212m = z16;
        if (!z16) {
            this.f144217r = System.currentTimeMillis();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f144219t > 300000) {
            m2.j("MicroMsg.MemoryWatchDog", "onAppForeground: forward check", null);
            this.f144219t = jCurrentTimeMillis;
            ((rd5.t0) rd5.t0.f344539d).A("MicroMsg.MemoryWatchDog");
            ((rd5.t0) rd5.t0.f344539d).k(this, 300000L, "MicroMsg.MemoryWatchDog");
        }
    }

    public final void m(s3 s3Var, boolean z16) {
        MMTrimMemoryEvent mMTrimMemoryEvent = new MMTrimMemoryEvent();
        mj mjVar = mMTrimMemoryEvent.f51835g;
        mjVar.getClass();
        int i16 = s3Var.f19884e;
        mjVar.getClass();
        mjVar.getClass();
        mjVar.getClass();
        mjVar.getClass();
        if (z16) {
            mjVar.getClass();
            x8.O((String) s3Var.f19882c.get("summary.graphics"), 0);
            mjVar.getClass();
            x8.O((String) s3Var.f19882c.get("summary.native-heap"), 0);
            mjVar.getClass();
            mjVar.getClass();
        }
        mMTrimMemoryEvent.e();
    }

    public void n(w2 factory) {
        this.f144222w = factory;
        ConcurrentHashMap concurrentHashMap = com.tencent.mm.matrix.monitor.l0.f64774a;
        kotlin.jvm.internal.o.g(factory, "factory");
        String tag = factory.getTag();
        ConcurrentHashMap concurrentHashMap2 = com.tencent.mm.matrix.monitor.l0.f64774a;
        if (concurrentHashMap2.contains(tag)) {
            throw new RuntimeException("Tag of ExtraInfoFactory conflict");
        }
        kotlin.jvm.internal.o.d(tag);
        concurrentHashMap2.put(tag, factory);
    }

    public final void o(s3 s3Var, int i16) {
        m2.j("MicroMsg.MemoryWatchDog", "check triggerMemoryHook", null);
        if (this.f144221v) {
            long j16 = s3Var.f19893n;
            if (j16 > this.f144215p || s3Var.f19904y > this.f144216q) {
                long j17 = j16 + DownloadHelper.SAVE_LENGTH;
                this.f144215p = j17;
                if (this.f144216q < 2097152) {
                    this.f144216q = s3Var.f19904y + 102400;
                } else {
                    this.f144216q = Database.DictDefaultMatchValue;
                }
                m2.j("MicroMsg.MemoryWatchDog", "trigger report, next threshold : native %s pss %s, isFg=%s, fgSvs=%s, bgDur=%s", Long.valueOf(j17), Long.valueOf(this.f144216q), Boolean.valueOf(s3Var.f19887h), Arrays.toString(((ArrayList) s3Var.f19889j).toArray()), Long.valueOf(s3Var.f19902w));
                if (i16 != 3) {
                    m2.j("MicroMsg.MemoryWatchDog", "not SOURCE_AUTO_CHECK, dumpForegroundService", null);
                    e(s3Var);
                }
                ((me3.c) ke3.a.INSTANCE.a(me3.c.class)).s(false);
                return;
            }
            return;
        }
        if ((s3Var.f19893n > 209715200 || s3Var.f19904y > 1048576) && Build.VERSION.SDK_INT >= 26) {
            m2.j("MicroMsg.MemoryWatchDog", "trigger hook", null);
            StringBuilder sb6 = new StringBuilder("<cmd><diagnostic><MemoryHook enable='1' source='auto' process='");
            sb6.append(a3.q() ? "mm" : a3.m() ? "appbrand" : a3.v() ? "tools" : FlattProperty.PROC_ALL);
            sb6.append("' duration='24' hook='.*com\\.tencent\\.mm.*\\.so$;.*libhwui\\.so$;.*libEGL\\.so$;.*libGLES.*\\.so$;.*libstagefright_foundation\\.so$;.*libstagefright\\.so$;.*libandroidfw\\.so$' stack='1' min='0' max='0' force='1' enableExpt='0' sampling='1' mmap='0'/></diagnostic></cmd>");
            ke3.a.INSTANCE.c(sb6.toString());
            ArrayList arrayList = new ArrayList();
            IDKey iDKey = new IDKey(1571, 1, 1);
            IDKey iDKey2 = new IDKey(1571, a3.q() ? 30 : a3.m() ? 31 : (a3.v() || a3.u()) ? 32 : -1, 1);
            arrayList.add(iDKey);
            arrayList.add(iDKey2);
            ql3.f.INSTANCE.b(arrayList, false);
            this.f144221v = true;
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (vs4.c.a()) {
                if (r4.H("diagnostic_storage").i("KEY_ENABLE_HOOK_TOAST", true)) {
                    ((rd5.t0) rd5.t0.f344539d).B(new g0(this));
                } else {
                    m2.j("MicroMsg.MemoryWatchDog", "skip toast", null);
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (a3.m() || a3.v()) {
            String str = activity.toString() + ":" + activity.hashCode();
            Set set = this.f144210h;
            ((HashSet) set).add(str);
            m2.j("MicroMsg.MemoryWatchDog", "onActivityCreated: %s, mActivities.size = %s", str, Integer.valueOf(((HashSet) set).size()));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (a3.m() || a3.v()) {
            String str = activity.toString() + ":" + activity.hashCode();
            Set set = this.f144210h;
            ((HashSet) set).remove(str);
            m2.j("MicroMsg.MemoryWatchDog", "onActivityDestroyed: %s, mActivities.size = %s", str, Integer.valueOf(((HashSet) set).size()));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.f144209g = activity.getClass().getSimpleName();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        this.f144209g = activity.getClass().getSimpleName();
        long jUptimeMillis = SystemClock.uptimeMillis();
        boolean z16 = jUptimeMillis - this.f144225z > 2000;
        this.f144225z = jUptimeMillis;
        if (z16) {
            ((rd5.t0) rd5.t0.f344539d).j(new f0(this, 1), 2000L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        boolean z16 = jUptimeMillis - this.f144225z > 2000;
        this.f144225z = jUptimeMillis;
        if (z16) {
            ((rd5.t0) rd5.t0.f344539d).j(new f0(this, 2), 2000L);
        }
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        d(false);
        this.f144219t = System.currentTimeMillis();
        ((rd5.t0) rd5.t0.f344539d).k(this, this.f144212m ? 300000L : 1800000L, "MicroMsg.MemoryWatchDog");
    }
}
