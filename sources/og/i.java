package og;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final Handler f319445a = new Handler(Looper.getMainLooper());

    public static final boolean a() {
        return o.b(Thread.currentThread(), Looper.getMainLooper().getThread());
    }

    public static final void b(Runnable run) {
        o.g(run, "run");
        if (a()) {
            run.run();
        } else {
            f319445a.post(run);
        }
    }
}
