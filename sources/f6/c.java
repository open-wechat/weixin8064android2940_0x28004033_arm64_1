package f6;

import android.os.Handler;
import android.os.Looper;
import d6.l;
import java.util.concurrent.Executor;

/* loaded from: classes11.dex */
public class c implements a {

    /* renamed from: a, reason: collision with root package name */
    public final l f226058a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f226059b = new Handler(Looper.getMainLooper());

    /* renamed from: c, reason: collision with root package name */
    public final Executor f226060c = new b(this);

    public c(Executor executor) {
        this.f226058a = new l(executor);
    }

    public void a(Runnable runnable) {
        this.f226058a.execute(runnable);
    }
}
