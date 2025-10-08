package i6;

import com.eclipsesource.mmv8.Platform;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public final class f {

    /* renamed from: c, reason: collision with root package name */
    public static final f f267147c = new f();

    /* renamed from: a, reason: collision with root package name */
    public final ExecutorService f267148a;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f267149b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.concurrent.ExecutorService] */
    public f() {
        ThreadPoolExecutor threadPoolExecutorNewCachedThreadPool;
        String property = System.getProperty("java.runtime.name");
        if (property == null ? false : property.toLowerCase(Locale.US).contains(Platform.ANDROID)) {
            c cVar = c.f267142b;
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(c.f267143c, c.f267144d, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            threadPoolExecutorNewCachedThreadPool = threadPoolExecutor;
        } else {
            threadPoolExecutorNewCachedThreadPool = Executors.newCachedThreadPool();
        }
        this.f267148a = threadPoolExecutorNewCachedThreadPool;
        Executors.newSingleThreadScheduledExecutor();
        this.f267149b = new e(null);
    }
}
