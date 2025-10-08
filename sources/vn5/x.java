package vn5;

import java.util.Iterator;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* loaded from: classes14.dex */
public final class x implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        try {
            Iterator it = y.f385193h.keySet().iterator();
            while (it.hasNext()) {
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) it.next();
                if (scheduledThreadPoolExecutor.isShutdown()) {
                    it.remove();
                } else {
                    scheduledThreadPoolExecutor.purge();
                }
            }
        } catch (Throwable th6) {
            sn5.f.b(th6);
            zn5.m.a(th6);
        }
    }
}
