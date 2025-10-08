package com.tencent.matrix.batterycanary.monitor.feature;

import android.os.Handler;
import android.os.HandlerThread;
import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$ProcessInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import vi.j;
import yg.y2;

/* loaded from: classes11.dex */
class JiffiesMonitorFeature$ThreadWatchDog implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public long f33991d;

    /* renamed from: e, reason: collision with root package name */
    public final List f33992e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public Handler f33993f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f33994g;

    public JiffiesMonitorFeature$ThreadWatchDog(c cVar) {
        this.f33994g = cVar;
    }

    public void a() {
        synchronized (this.f33992e) {
            j.c("Matrix.battery.JiffiesMonitorFeature", "ThreadWatchDog start watching, count = " + ((ArrayList) this.f33992e).size(), new Object[0]);
            if (!((ArrayList) this.f33992e).isEmpty()) {
                HandlerThread handlerThread = new HandlerThread("matrix_watchdog");
                handlerThread.start();
                Handler handler = new Handler(handlerThread.getLooper());
                this.f33993f = handler;
                long j16 = 0 + 300000;
                this.f33991d = j16;
                handler.postDelayed(this, j16);
            }
        }
    }

    public void b(int i16, int i17) {
        synchronized (this.f33992e) {
            Iterator it = ((ArrayList) this.f33992e).iterator();
            while (it.hasNext()) {
                JiffiesMonitorFeature$ProcessInfo.ThreadInfo threadInfo = (JiffiesMonitorFeature$ProcessInfo.ThreadInfo) it.next();
                if (threadInfo.f33986a == i16 && threadInfo.f33987b == i17) {
                    return;
                }
            }
            List list = this.f33992e;
            JiffiesMonitorFeature$ProcessInfo.ThreadInfo threadInfo2 = new JiffiesMonitorFeature$ProcessInfo.ThreadInfo();
            threadInfo2.f33986a = i16;
            threadInfo2.f33987b = i17;
            ((ArrayList) list).add(threadInfo2);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        j.c("Matrix.battery.JiffiesMonitorFeature", "threadWatchDog start, size = " + ((ArrayList) this.f33992e).size() + ", delayMillis = " + this.f33991d, new Object[0]);
        ArrayList arrayList = new ArrayList();
        synchronized (this.f33992e) {
            Iterator it = ((ArrayList) this.f33992e).iterator();
            while (it.hasNext()) {
                JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesSnapshot threadJiffiesSnapshotC = JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesSnapshot.c((JiffiesMonitorFeature$ProcessInfo.ThreadInfo) it.next());
                if (threadJiffiesSnapshotC != null) {
                    threadJiffiesSnapshotC.f33980d = false;
                    arrayList.add(threadJiffiesSnapshotC);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            y2 y2Var = new y2();
            y2Var.f436550a = arrayList;
            this.f33994g.f436284a.f423264d.f423212b.e(y2Var);
        }
        synchronized (this.f33992e) {
            long j16 = this.f33991d;
            if (j16 <= 300000) {
                Handler handler = this.f33993f;
                if (handler != null) {
                    this.f33991d = j16 + 300000;
                    handler.postDelayed(this, 300000L);
                }
            } else if (j16 <= 600000) {
                Handler handler2 = this.f33993f;
                if (handler2 != null) {
                    this.f33991d = j16 + 600000;
                    handler2.postDelayed(this, 600000L);
                }
            } else {
                synchronized (this.f33992e) {
                    ((ArrayList) this.f33992e).clear();
                }
            }
        }
    }
}
