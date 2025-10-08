package vi;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes11.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static volatile HandlerThread f381926a;

    /* renamed from: b, reason: collision with root package name */
    public static volatile Handler f381927b;

    /* renamed from: c, reason: collision with root package name */
    public static volatile Handler f381928c = new Handler(Looper.getMainLooper());

    /* renamed from: d, reason: collision with root package name */
    public static final HashSet f381929d = new HashSet();

    public static Handler a() {
        if (f381927b == null) {
            b();
        }
        return f381927b;
    }

    public static HandlerThread b() {
        HandlerThread handlerThread;
        synchronized (g.class) {
            if (f381926a == null) {
                f381926a = new HandlerThread("default_matrix_thread");
                f381926a.start();
                f381927b = new Handler(f381926a.getLooper());
                f381926a.getLooper().setMessageLogging(null);
                j.f("Matrix.HandlerThread", "create default handler thread, we should use these thread normal, isDebug:%s", Boolean.FALSE);
            }
            handlerThread = f381926a;
        }
        return handlerThread;
    }

    public static synchronized HandlerThread c(String str, int i16) {
        HandlerThread handlerThread;
        Iterator it = f381929d.iterator();
        while (it.hasNext()) {
            if (!((HandlerThread) it.next()).isAlive()) {
                it.remove();
                j.f("Matrix.HandlerThread", "warning: remove dead handler thread with name %s", str);
            }
        }
        handlerThread = new HandlerThread(str);
        handlerThread.setPriority(i16);
        handlerThread.start();
        HashSet hashSet = f381929d;
        hashSet.add(handlerThread);
        j.f("Matrix.HandlerThread", "warning: create new handler thread with name %s, alive thread size:%d", str, Integer.valueOf(hashSet.size()));
        return handlerThread;
    }
}
