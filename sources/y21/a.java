package y21;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import rn5.q;
import rx.schedulers.Schedulers;

/* loaded from: classes8.dex */
public class a implements Executor {

    /* renamed from: f, reason: collision with root package name */
    public static a f428781f;

    /* renamed from: e, reason: collision with root package name */
    public final Handler f428783e = new Handler(Looper.getMainLooper());

    /* renamed from: d, reason: collision with root package name */
    public final q f428782d = Schedulers.from(this);

    public static q a() {
        if (f428781f == null) {
            synchronized (a.class) {
                if (f428781f == null) {
                    f428781f = new a();
                }
            }
        }
        return f428781f.f428782d;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f428783e.post(runnable);
    }
}
