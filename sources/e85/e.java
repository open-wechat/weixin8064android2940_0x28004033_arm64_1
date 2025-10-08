package e85;

import android.opengl.EGLContext;
import android.os.Handler;
import android.os.HandlerThread;
import java.io.Closeable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o0;
import oh5.n;
import th5.l;

/* loaded from: classes13.dex */
public final class e extends o0 implements Closeable {

    /* renamed from: o, reason: collision with root package name */
    public static int f219800o;

    /* renamed from: e, reason: collision with root package name */
    public final String f219801e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f219802f;

    /* renamed from: g, reason: collision with root package name */
    public final ReentrantReadWriteLock f219803g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f219804h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f219805i;

    /* renamed from: m, reason: collision with root package name */
    public final ConcurrentLinkedQueue f219806m;

    /* renamed from: n, reason: collision with root package name */
    public l85.d f219807n;

    public e(int i16, String name, int i17, i iVar) {
        if ((i17 & 1) != 0) {
            i16 = f219800o;
            f219800o = i16 + 1;
        }
        name = (i17 & 2) != 0 ? "" : name;
        o.g(name, "name");
        this.f219801e = "MicroMsg.MVR.GLHandlerThread-" + name + '-' + i16;
        this.f219803g = new ReentrantReadWriteLock();
        this.f219804h = oh5.h.a(new d(name, i16));
        this.f219805i = oh5.h.a(new c(this));
        this.f219806m = new ConcurrentLinkedQueue();
    }

    public final void A(EGLContext eGLContext) {
        String tag = this.f219801e;
        o.g(tag, "tag");
        n85.c.f309425a.i(tag, "bindGLEnvironment", new Object[0]);
        ((HandlerThread) ((n) this.f219804h).getValue()).start();
        z().post(new a(this, eGLContext));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        String tag = this.f219801e;
        o.g(tag, "tag");
        n85.c.f309425a.i(tag, "close", new Object[0]);
        z().post(new b(this));
        ((HandlerThread) ((n) this.f219804h).getValue()).quitSafely();
    }

    @Override // kotlinx.coroutines.o0
    public void t(l context, Runnable block) {
        o.g(context, "context");
        o.g(block, "block");
        if (o.b((HandlerThread) ((n) this.f219804h).getValue(), Thread.currentThread())) {
            block.run();
            return;
        }
        Handler handlerZ = this.f219802f ? z() : null;
        if (handlerZ != null) {
            handlerZ.post(block);
            return;
        }
        ReentrantReadWriteLock.ReadLock lock = this.f219803g.readLock();
        lock.lock();
        try {
            if (this.f219802f) {
                String tag = this.f219801e;
                o.g(tag, "tag");
                n85.c.f309425a.i(tag, "direct dispatch in lock scope", new Object[0]);
                z().post(block);
            } else {
                String tag2 = this.f219801e;
                o.g(tag2, "tag");
                n85.c.f309425a.i(tag2, "enqueue block", new Object[0]);
                this.f219806m.add(block);
            }
        } finally {
            lock.unlock();
        }
    }

    public final Handler z() {
        return (Handler) ((n) this.f219805i).getValue();
    }
}
