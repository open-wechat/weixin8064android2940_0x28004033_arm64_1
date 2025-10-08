package ib5;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class b implements d.b {

    /* renamed from: d, reason: collision with root package name */
    public final Handler f269218d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f269219e = new ConcurrentHashMap();

    public b() {
        HandlerThread handlerThread = new HandlerThread("dns-main");
        handlerThread.start();
        this.f269218d = new Handler(handlerThread.getLooper());
    }

    public void a(Runnable runnable) {
        Runnable runnable2;
        if (runnable == null || (runnable2 = (Runnable) ((ConcurrentHashMap) this.f269219e).get(runnable)) == null) {
            return;
        }
        this.f269218d.removeCallbacks(runnable2);
    }

    public void b(Runnable runnable, long j16) {
        d.a aVar = new d.a(runnable);
        if (0 >= j16) {
            execute(aVar);
        } else {
            ((ConcurrentHashMap) this.f269219e).put(runnable, aVar);
            this.f269218d.postDelayed(aVar, j16);
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (runnable != null) {
            this.f269218d.post(new d.a(runnable));
        }
    }
}
