package d6;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* loaded from: classes11.dex */
public class l implements Executor {

    /* renamed from: e, reason: collision with root package name */
    public final Executor f208250e;

    /* renamed from: g, reason: collision with root package name */
    public volatile Runnable f208252g;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayDeque f208249d = new ArrayDeque();

    /* renamed from: f, reason: collision with root package name */
    public final Object f208251f = new Object();

    public l(Executor executor) {
        this.f208250e = executor;
    }

    public void a() {
        synchronized (this.f208251f) {
            Runnable runnable = (Runnable) this.f208249d.poll();
            this.f208252g = runnable;
            if (runnable != null) {
                this.f208250e.execute(this.f208252g);
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        synchronized (this.f208251f) {
            this.f208249d.add(new k(this, runnable));
            if (this.f208252g == null) {
                a();
            }
        }
    }
}
