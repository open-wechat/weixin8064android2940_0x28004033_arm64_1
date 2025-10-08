package com.tencent.matrix.batterycanary.monitor.feature;

import ah.o;
import android.content.Context;
import android.os.Handler;
import android.os.Process;
import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies;
import com.tencent.mm.feature.performance.c2$$c;
import dh.u0;
import dh.u1;
import f4.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import vi.j;
import xg.a0;
import yg.x2;
import yg.y2;

/* loaded from: classes11.dex */
public final class c extends yg.a {

    /* renamed from: b */
    public final JiffiesMonitorFeature$ThreadWatchDog f34010b = new JiffiesMonitorFeature$ThreadWatchDog(this);

    /* renamed from: c */
    public final JiffiesMonitorFeature$ThreadWatchDog f34011c = new JiffiesMonitorFeature$ThreadWatchDog(this);

    @Override // yg.a, yg.e3
    public void a(boolean z16) {
        super.a(z16);
        JiffiesMonitorFeature$ThreadWatchDog jiffiesMonitorFeature$ThreadWatchDog = this.f34010b;
        JiffiesMonitorFeature$ThreadWatchDog jiffiesMonitorFeature$ThreadWatchDog2 = this.f34011c;
        if (z16) {
            jiffiesMonitorFeature$ThreadWatchDog.a();
            synchronized (jiffiesMonitorFeature$ThreadWatchDog2.f33992e) {
                Handler handler = jiffiesMonitorFeature$ThreadWatchDog2.f33993f;
                if (handler != null) {
                    handler.removeCallbacks(jiffiesMonitorFeature$ThreadWatchDog2);
                    jiffiesMonitorFeature$ThreadWatchDog2.f33993f.getLooper().quit();
                    jiffiesMonitorFeature$ThreadWatchDog2.f33993f = null;
                }
            }
            return;
        }
        jiffiesMonitorFeature$ThreadWatchDog2.a();
        synchronized (jiffiesMonitorFeature$ThreadWatchDog.f33992e) {
            Handler handler2 = jiffiesMonitorFeature$ThreadWatchDog.f33993f;
            if (handler2 != null) {
                handler2.removeCallbacks(jiffiesMonitorFeature$ThreadWatchDog);
                jiffiesMonitorFeature$ThreadWatchDog.f33993f.getLooper().quit();
                jiffiesMonitorFeature$ThreadWatchDog.f33993f = null;
            }
        }
    }

    @Override // yg.e3
    public int b() {
        return Integer.MAX_VALUE;
    }

    @Override // yg.a, yg.e3
    public void c() {
        super.c();
        this.f436284a.f423264d.getClass();
    }

    @Override // yg.a
    public String i() {
        return "Matrix.battery.JiffiesMonitorFeature";
    }

    public JiffiesMonitorFeature$JiffiesSnapshot k(boolean z16) {
        boolean z17 = this.f436284a.f423264d.f423226p;
        if (z17 || z16) {
            return JiffiesMonitorFeature$JiffiesSnapshot.b(JiffiesMonitorFeature$ProcessInfo.a(Process.myPid(), z16), z17);
        }
        throw new IllegalStateException("stats nothing!");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v14, types: [java.util.ArrayList] */
    public JiffiesMonitorFeature$UidJiffiesSnapshot l() {
        JiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies jiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies;
        Context contextD = this.f436284a.d();
        a0 a0Var = this.f436284a.f423264d;
        JiffiesMonitorFeature$UidJiffiesSnapshot jiffiesMonitorFeature$UidJiffiesSnapshot = new JiffiesMonitorFeature$UidJiffiesSnapshot();
        List listN = zg.c.n(contextD);
        ArrayList arrayList = (ArrayList) listN;
        jiffiesMonitorFeature$UidJiffiesSnapshot.f33996e = new ArrayList(arrayList.size());
        int i16 = 0;
        j.c("Matrix.battery.JiffiesMonitorFeature", "currProcList: " + listN, new Object[0]);
        Iterator it = arrayList.iterator();
        long jLongValue = 0;
        while (it.hasNext()) {
            d dVar = (d) it.next();
            int iIntValue = ((Integer) dVar.f225778a).intValue();
            String strValueOf = String.valueOf(dVar.f225779b);
            if (u1.a(iIntValue)) {
                j.c("Matrix.battery.JiffiesMonitorFeature", "proc: " + iIntValue, new Object[i16]);
                JiffiesMonitorFeature$JiffiesSnapshot jiffiesMonitorFeature$JiffiesSnapshotB = JiffiesMonitorFeature$JiffiesSnapshot.b(JiffiesMonitorFeature$ProcessInfo.a(iIntValue, true), a0Var.f423226p);
                jiffiesMonitorFeature$JiffiesSnapshotB.f33973f = o.c(strValueOf);
                jLongValue += ((Long) jiffiesMonitorFeature$JiffiesSnapshotB.f33974g.f436542a).longValue();
                jiffiesMonitorFeature$UidJiffiesSnapshot.f33996e.add(jiffiesMonitorFeature$JiffiesSnapshotB);
            } else {
                u0 u0Var = a0Var.B;
                if (u0Var == null || (jiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies = (JiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies) ((c2$$c) u0Var).apply(dVar)) == null) {
                    j.c("Matrix.battery.JiffiesMonitorFeature", "skip: " + iIntValue, new Object[0]);
                    i16 = 0;
                    jLongValue = jLongValue;
                } else {
                    j.c("Matrix.battery.JiffiesMonitorFeature", "ipc: " + iIntValue, new Object[i16]);
                    JiffiesMonitorFeature$JiffiesSnapshot jiffiesMonitorFeature$JiffiesSnapshot = new JiffiesMonitorFeature$JiffiesSnapshot(null);
                    jiffiesMonitorFeature$JiffiesSnapshot.f33971d = jiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies.f33998d;
                    jiffiesMonitorFeature$JiffiesSnapshot.f33973f = jiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies.f33999e;
                    jiffiesMonitorFeature$JiffiesSnapshot.f33974g = x2.b(Long.valueOf(jiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies.f34000f));
                    ?? EmptyList = Collections.emptyList();
                    if (!jiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies.f34002h.isEmpty()) {
                        EmptyList = new ArrayList(jiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies.f34002h.size());
                        for (JiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies.IpcThreadJiffies ipcThreadJiffies : jiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies.f34002h) {
                            JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesSnapshot threadJiffiesSnapshot = new JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesSnapshot(Long.valueOf(ipcThreadJiffies.f34006g));
                            threadJiffiesSnapshot.f33979c = ipcThreadJiffies.f34004e;
                            threadJiffiesSnapshot.f33981e = ipcThreadJiffies.f34005f;
                            threadJiffiesSnapshot.f33978b = ipcThreadJiffies.f34003d;
                            threadJiffiesSnapshot.f33980d = true;
                            EmptyList.add(threadJiffiesSnapshot);
                            jLongValue = jLongValue;
                        }
                    }
                    y2 y2Var = new y2();
                    y2Var.f436550a = EmptyList;
                    jiffiesMonitorFeature$JiffiesSnapshot.f33975h = y2Var;
                    jiffiesMonitorFeature$JiffiesSnapshot.f33976i = x2.b(Integer.valueOf(EmptyList.size()));
                    jiffiesMonitorFeature$JiffiesSnapshot.f33973f = o.c(strValueOf);
                    jLongValue += ((Long) jiffiesMonitorFeature$JiffiesSnapshot.f33974g.f436542a).longValue();
                    jiffiesMonitorFeature$UidJiffiesSnapshot.f33996e.add(jiffiesMonitorFeature$JiffiesSnapshot);
                    i16 = 0;
                }
            }
        }
        jiffiesMonitorFeature$UidJiffiesSnapshot.f33995d = x2.b(Long.valueOf(jLongValue));
        return jiffiesMonitorFeature$UidJiffiesSnapshot;
    }

    public void m(boolean z16, int i16, int i17) {
        if (z16) {
            this.f34010b.b(i16, i17);
        } else {
            this.f34011c.b(i16, i17);
        }
    }
}
