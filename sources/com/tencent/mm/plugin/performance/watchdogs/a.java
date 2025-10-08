package com.tencent.mm.plugin.performance.watchdogs;

import android.app.ActivityManager;
import android.os.Debug;
import android.os.Process;
import android.text.TextUtils;
import c70.s3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c9;
import com.tencent.mm.sdk.platformtools.d9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class a implements Runnable {

    /* renamed from: e */
    public static final a f144198e = new a();

    /* renamed from: f */
    public static boolean f144199f = false;

    /* renamed from: g */
    public static int f144200g = 0;

    /* renamed from: d */
    public final ActivityManager f144201d = (ActivityManager) a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);

    @Override // java.lang.Runnable
    public void run() {
        Debug.MemoryInfo[] processMemoryInfo;
        ActivityManager activityManager = this.f144201d;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < runningAppProcesses.size(); i16++) {
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = runningAppProcesses.get(i16);
            String str = d9.f182035a;
            c9 c9Var = ga5.a.f236988a;
            if (Process.myUid() == runningAppProcessInfo.uid && !TextUtils.isEmpty(runningAppProcessInfo.processName) && runningAppProcessInfo.processName.startsWith("com.tencent.mm")) {
                s3 s3Var = new s3();
                s3Var.f19880a = runningAppProcesses.get(i16).pid;
                s3Var.f19881b = runningAppProcesses.get(i16).processName;
                arrayList.add(s3Var);
            } else {
                m2.e("AppbrandMemoryMonitor", "info with uid [%s] & process name [%s] is not current app [%s][%s]", Integer.valueOf(runningAppProcesses.get(i16).uid), runningAppProcesses.get(i16).processName, Integer.valueOf(Process.myUid()), "com.tencent.mm");
            }
        }
        int size = arrayList.size();
        s3[] s3VarArr = new s3[size];
        arrayList.toArray(s3VarArr);
        try {
            int[] iArr = new int[size];
            for (int i17 = 0; i17 < size; i17++) {
                iArr[i17] = s3VarArr[i17].f19880a;
            }
            processMemoryInfo = activityManager.getProcessMemoryInfo(iArr);
        } catch (Exception e16) {
            m2.n("AppbrandMemoryMonitor", e16, "", new Object[0]);
            processMemoryInfo = null;
        }
        if (processMemoryInfo != null) {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (v9.f182561c) {
                nh5.a.a(size, processMemoryInfo.length);
            }
            int i18 = 0;
            for (int i19 = 0; i19 < Math.min(processMemoryInfo.length, size); i19++) {
                Debug.MemoryInfo memoryInfo = processMemoryInfo[i19];
                if (memoryInfo != null) {
                    memoryInfo.getTotalPss();
                    s3VarArr[i19].f19904y = processMemoryInfo[i19].getTotalPss();
                    i18 += s3VarArr[i19].f19904y;
                }
            }
            if (i18 > f144200g) {
                f144199f = true;
            } else {
                f144199f = false;
            }
        } else {
            m2.e("AppbrandMemoryMonitor", "pidMemInfoArray2 == null", null);
        }
        ((rd5.t0) rd5.t0.f344539d).k(this, 300000L, "AppbrandMemoryMonitor");
    }
}
