package sy0;

import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public class a implements b {

    /* renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f359529a = Executors.newSingleThreadScheduledExecutor();

    @Override // sy0.b
    public Future a(Runnable runnable, long j16, long j17) {
        return this.f359529a.scheduleWithFixedDelay(runnable, j16, j17, TimeUnit.MILLISECONDS);
    }
}
