package qd5;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

/* loaded from: classes15.dex */
public class n {

    /* renamed from: d, reason: collision with root package name */
    public static volatile n f335765d;

    /* renamed from: a, reason: collision with root package name */
    public HandlerThread f335766a;

    /* renamed from: b, reason: collision with root package name */
    public Handler f335767b;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f335768c;

    public n() {
        this.f335767b = null;
        this.f335768c = null;
        if (this.f335766a == null) {
            HandlerThread handlerThread = new HandlerThread("SoterGenKeyHandlerThreadName");
            this.f335766a = handlerThread;
            handlerThread.start();
            if (this.f335766a.getLooper() != null) {
                this.f335767b = new Handler(this.f335766a.getLooper());
            } else {
                gd5.h.b("Soter.SoterTaskThread", "soter: task looper is null! use main looper as the task looper", new Object[0]);
                this.f335767b = new Handler(Looper.getMainLooper());
            }
        }
        this.f335768c = new Handler(Looper.getMainLooper());
    }

    public static n a() {
        n nVar;
        if (f335765d != null) {
            return f335765d;
        }
        synchronized (n.class) {
            if (f335765d == null) {
                f335765d = new n();
            }
            nVar = f335765d;
        }
        return nVar;
    }

    public void b(Runnable runnable) {
        this.f335768c.post(runnable);
    }

    public void c(Runnable runnable) {
        this.f335767b.post(runnable);
    }
}
