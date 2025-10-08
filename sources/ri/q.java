package ri;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.MessageQueue;
import java.lang.reflect.Field;

/* loaded from: classes11.dex */
public class q extends g0 {

    /* renamed from: e */
    public static li.c f346081e;

    /* renamed from: f */
    public static HandlerThread f346082f;

    /* renamed from: g */
    public static Handler f346083g;

    /* renamed from: h */
    public static Runnable f346084h;

    public q(li.c cVar) {
        f346081e = cVar;
    }

    @Override // ri.g0
    public void d() {
        super.d();
        if (f346081e.f298248e) {
            f346082f = new HandlerThread("IdleHandlerLagThread");
            f346084h = new n();
            try {
                MessageQueue queue = Looper.getMainLooper().getQueue();
                Field declaredField = MessageQueue.class.getDeclaredField("mIdleHandlers");
                declaredField.setAccessible(true);
                declaredField.set(queue, new o());
                f346082f.start();
                f346083g = new Handler(f346082f.getLooper());
            } catch (Throwable th6) {
                vi.j.b("Matrix.IdleHandlerLagTracer", "reflect idle handler error = " + th6.getMessage(), new Object[0]);
            }
        }
    }

    @Override // ri.g0
    public void f() {
        super.f();
        if (f346081e.f298248e) {
            f346083g.removeCallbacksAndMessages(null);
        }
    }
}
