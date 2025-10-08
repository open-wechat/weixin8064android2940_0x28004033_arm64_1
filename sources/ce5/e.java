package ce5;

import android.os.Handler;
import android.os.SystemClock;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public class e extends ThreadPoolExecutor implements a {

    /* renamed from: d */
    public final int f23278d;

    /* renamed from: e */
    public final int f23279e;

    /* renamed from: f */
    public int f23280f;

    /* renamed from: g */
    public final /* synthetic */ f f23281g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, int i16, int i17) {
        super(i16, i17, 10L, TimeUnit.MINUTES, new LinkedBlockingQueue(), new c(fVar), new d(fVar));
        this.f23281g = fVar;
        this.f23280f = 1;
        this.f23278d = i16;
        this.f23279e = i17;
    }

    @Override // ce5.a
    public void a(de5.l lVar) {
        long delay = lVar.getDelay(TimeUnit.MILLISECONDS);
        if (delay <= 0) {
            execute(lVar);
        } else {
            Handler handler = this.f23281g.f23283f;
            handler.sendMessageAtTime(handler.obtainMessage(0, lVar), SystemClock.uptimeMillis() + delay);
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable runnable, Throwable th6) {
        super.afterExecute(runnable, th6);
        if (getQueue().isEmpty()) {
            int corePoolSize = getCorePoolSize();
            int i16 = this.f23278d;
            if (corePoolSize > i16) {
                setCorePoolSize(i16);
                this.f23280f = 1;
                rd5.o.f344523c.w("ColdPool", "reset to corePoolSize(%s)", Integer.valueOf(i16));
            }
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        int i16;
        int corePoolSize = getCorePoolSize();
        if (getQueue().size() >= this.f23280f * 10 && (i16 = corePoolSize + 1) <= this.f23279e) {
            setCorePoolSize(i16);
            rd5.o.f344523c.w("ColdPool", "increment to expand cold pool; queue size=%s currentCoreSize=%s bufferSizeFactor=%s", Integer.valueOf(getQueue().size()), Integer.valueOf(corePoolSize), Integer.valueOf(this.f23280f));
            this.f23280f++;
        }
        super.execute(runnable);
    }
}
