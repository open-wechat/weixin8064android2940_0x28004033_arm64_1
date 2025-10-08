package dr4;

import android.os.Handler;
import android.os.HandlerThread;

/* loaded from: classes9.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    public static final HandlerThread f215696a = new HandlerThread("RecoveryWorker");

    /* renamed from: b, reason: collision with root package name */
    public static boolean f215697b = false;

    /* renamed from: c, reason: collision with root package name */
    public static Handler f215698c;

    public static Handler a() {
        synchronized (r.class) {
            if (!f215697b) {
                f215697b = true;
                HandlerThread handlerThread = f215696a;
                handlerThread.start();
                f215698c = new Handler(handlerThread.getLooper());
            }
        }
        return f215698c;
    }
}
