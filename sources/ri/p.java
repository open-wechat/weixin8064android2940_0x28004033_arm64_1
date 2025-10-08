package ri;

import android.os.Handler;
import android.os.MessageQueue;

/* loaded from: classes11.dex */
public class p implements MessageQueue.IdleHandler {

    /* renamed from: d, reason: collision with root package name */
    public final MessageQueue.IdleHandler f346080d;

    public p(MessageQueue.IdleHandler idleHandler) {
        this.f346080d = idleHandler;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        Handler handler = q.f346083g;
        Runnable runnable = q.f346084h;
        q.f346081e.getClass();
        handler.postDelayed(runnable, 2000);
        boolean zQueueIdle = this.f346080d.queueIdle();
        q.f346083g.removeCallbacks(q.f346084h);
        return zQueueIdle;
    }
}
