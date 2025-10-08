package dr4;

import android.content.Context;
import hr4.u;
import java.lang.Thread;

/* loaded from: classes11.dex */
public class f implements Thread.UncaughtExceptionHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f215682a;

    public f(Context context) {
        this.f215682a = context;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th6) throws Throwable {
        u.c("MicroMsg.recovery.initializer", "recovery process crash, thread = " + thread.getName(), th6, new Object[0]);
        u.a(this.f215682a);
    }
}
