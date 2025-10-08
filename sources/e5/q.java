package e5;

import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes11.dex */
public abstract class q {

    /* renamed from: a */
    public volatile i5.b f218613a;

    /* renamed from: b */
    public Executor f218614b;

    /* renamed from: c */
    public i5.f f218615c;

    /* renamed from: d */
    public final j f218616d;

    /* renamed from: e */
    public boolean f218617e;

    /* renamed from: f */
    public boolean f218618f;

    /* renamed from: g */
    public List f218619g;

    /* renamed from: h */
    public final ReentrantReadWriteLock f218620h = new ReentrantReadWriteLock();

    /* renamed from: i */
    public final ThreadLocal f218621i = new ThreadLocal();

    public q() {
        new ConcurrentHashMap();
        this.f218616d = d();
    }

    public void a() {
        if (this.f218617e) {
            return;
        }
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void b() {
        if (!((j5.c) this.f218615c.R()).f276855d.inTransaction() && this.f218621i.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    public void c() {
        a();
        i5.b bVarR = this.f218615c.R();
        this.f218616d.c(bVarR);
        ((j5.c) bVarR).a();
    }

    public abstract j d();

    public abstract i5.f e(a aVar);

    public void f() {
        ((j5.c) this.f218615c.R()).b();
        if (((j5.c) this.f218615c.R()).f276855d.inTransaction()) {
            return;
        }
        j jVar = this.f218616d;
        if (jVar.f218589d.compareAndSet(false, true)) {
            jVar.f218588c.f218614b.execute(jVar.f218594i);
        }
    }

    public Cursor g(i5.h hVar, CancellationSignal cancellationSignal) {
        a();
        b();
        if (cancellationSignal == null) {
            return ((j5.c) this.f218615c.R()).f(hVar);
        }
        j5.c cVar = (j5.c) this.f218615c.R();
        return cVar.f276855d.rawQueryWithFactory(new j5.b(cVar, hVar), hVar.a(), j5.c.f276854e, null, cancellationSignal);
    }

    public void h() {
        ((j5.c) this.f218615c.R()).j();
    }
}
