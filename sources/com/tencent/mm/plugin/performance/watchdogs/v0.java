package com.tencent.mm.plugin.performance.watchdogs;

import android.app.ActivityManager;
import android.os.Debug;
import android.os.Process;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public class v0 implements Runnable {

    /* renamed from: g */
    public static final v0 f144334g = new v0();

    /* renamed from: d */
    public boolean f144335d = false;

    /* renamed from: e */
    public int f144336e = 0;

    /* renamed from: f */
    public final ActivityManager f144337f = (ActivityManager) a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);

    public final List a() {
        Debug.MemoryInfo memoryInfo;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ActivityManager activityManager = this.f144337f;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        ArrayList arrayList = new ArrayList();
        if (runningAppProcesses != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                int iMyUid = Process.myUid();
                int i16 = runningAppProcessInfo.uid;
                if (iMyUid != i16) {
                    m2.e("MicroMsg.ProcessWatchDog", "info with uid [%s] & process name [%s] is not current app [%s]", Integer.valueOf(i16), runningAppProcessInfo.processName, Integer.valueOf(Process.myUid()));
                } else {
                    Debug.MemoryInfo[] processMemoryInfo = activityManager.getProcessMemoryInfo(new int[]{runningAppProcessInfo.pid});
                    u0 u0Var = new u0(runningAppProcessInfo.processName, runningAppProcessInfo.pid);
                    if (processMemoryInfo != null && processMemoryInfo.length == 1 && (memoryInfo = processMemoryInfo[0]) != null) {
                        u0Var.f144332c = memoryInfo.getTotalPss();
                    }
                    arrayList.add(u0Var);
                }
            }
        }
        m2.j("MicroMsg.ProcessWatchDog", "dumpProcess cost: %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = (ArrayList) a();
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new IDKey(1474, 0, 1));
            if (size <= 127) {
                arrayList2.add(new IDKey(1474, size, 1));
            }
            ql3.f.INSTANCE.b(arrayList2, false);
            int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_process_watchdog_count_threshold_v2, 12);
            Iterator it = arrayList.iterator();
            long j16 = 0;
            while (it.hasNext()) {
                j16 += ((u0) it.next()).f144332c;
            }
            String strReplace = Arrays.toString(arrayList.toArray()).replace(",", ";");
            if (size >= iSa && size > this.f144336e) {
                this.f144336e = size;
                ql3.f.INSTANCE.c(20846, Integer.valueOf(size), strReplace, Long.valueOf(j16));
            }
            m2.j("MicroMsg.ProcessWatchDog", "DumpProcesses: %s || pssSum : %s", strReplace, Long.valueOf(j16));
        }
        ((rd5.t0) rd5.t0.f344539d).j(this, this.f144335d ? 300000L : 1800000L);
    }
}
