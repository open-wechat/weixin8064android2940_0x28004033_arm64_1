package u21;

import java.io.IOException;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes8.dex */
public class r implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t f369163d;

    public r(t tVar) {
        this.f369163d = tVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(4);
        while (true) {
            t tVar = this.f369163d;
            if (!tVar.f369165a) {
                return;
            } else {
                try {
                    scheduledExecutorServiceNewScheduledThreadPool.submit(new q(tVar, tVar.f369168d.accept()));
                } catch (IOException unused) {
                }
            }
        }
    }
}
