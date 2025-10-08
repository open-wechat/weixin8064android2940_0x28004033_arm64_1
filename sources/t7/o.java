package t7;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public enum o {
    INSTANCE;


    /* renamed from: g, reason: collision with root package name */
    public static final int f361945g = Runtime.getRuntime().availableProcessors() + 1;

    /* renamed from: d, reason: collision with root package name */
    public ExecutorService f361947d;

    /* renamed from: e, reason: collision with root package name */
    public ExecutorService f361948e;

    o() {
        this.f361947d = null;
        this.f361948e = null;
        int iMax = Math.max(f361945g, 5);
        int iMax2 = Math.max(iMax / 2, 4);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f361947d = new ThreadPoolExecutor(1, iMax2, 500L, timeUnit, new LinkedBlockingQueue(), new m(this));
        this.f361948e = new ThreadPoolExecutor(iMax - 1, iMax, 500L, timeUnit, new LinkedBlockingQueue(), new n(this));
    }
}
