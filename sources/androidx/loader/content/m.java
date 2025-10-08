package androidx.loader.content;

import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes11.dex */
public abstract class m {

    /* renamed from: i, reason: collision with root package name */
    public static final Executor f7361i;

    /* renamed from: m, reason: collision with root package name */
    public static j f7362m;

    /* renamed from: d, reason: collision with root package name */
    public final l f7363d;

    /* renamed from: e, reason: collision with root package name */
    public final FutureTask f7364e;

    /* renamed from: f, reason: collision with root package name */
    public volatile k f7365f = k.PENDING;

    /* renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f7366g = new AtomicBoolean();

    /* renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f7367h = new AtomicBoolean();

    static {
        f fVar = new f();
        f7361i = new ThreadPoolExecutor(5, 128, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue(10), fVar);
    }

    public m() {
        g gVar = new g(this);
        this.f7363d = gVar;
        this.f7364e = new h(this, gVar);
    }

    public Object a(Object obj) {
        j jVar;
        synchronized (m.class) {
            if (f7362m == null) {
                f7362m = new j();
            }
            jVar = f7362m;
        }
        jVar.obtainMessage(1, new i(this, obj)).sendToTarget();
        return obj;
    }
}
