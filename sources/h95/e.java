package h95;

import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.m2;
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
    public static int f260202o;

    /* renamed from: e, reason: collision with root package name */
    public final String f260203e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f260204f;

    /* renamed from: g, reason: collision with root package name */
    public final ReentrantReadWriteLock f260205g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f260206h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f260207i;

    /* renamed from: m, reason: collision with root package name */
    public final ConcurrentLinkedQueue f260208m;

    /* renamed from: n, reason: collision with root package name */
    public m95.d f260209n;

    public e(int i16, String name, int i17, i iVar) {
        if ((i17 & 1) != 0) {
            i16 = f260202o;
            f260202o = i16 + 1;
        }
        name = (i17 & 2) != 0 ? "" : name;
        o.g(name, "name");
        this.f260203e = "MicroMsg.MVR.GLHandlerThread-" + name + '-' + i16;
        this.f260205g = new ReentrantReadWriteLock();
        this.f260206h = oh5.h.a(new d(name, i16));
        this.f260207i = oh5.h.a(new c(this));
        this.f260208m = new ConcurrentLinkedQueue();
    }

    public final HandlerThread A() {
        return (HandlerThread) ((n) this.f260206h).getValue();
    }

    public final void B(EGLContext eGLContext) {
        m2.j(this.f260203e, "bindGLEnvironment", null);
        A().start();
        z().post(new a(this, eGLContext));
    }

    public final boolean C() {
        if (o.b(Looper.myLooper(), A().getLooper())) {
            D();
        } else {
            z().post(new b(this));
        }
        return A().quitSafely();
    }

    public final void D() {
        m2.j(this.f260203e, "release gl environment, " + this.f260209n, null);
        m95.d dVar = this.f260209n;
        if (dVar != null) {
            m95.c cVar = m95.c.f303663a;
            ((m95.b) m95.c.f303664b).getClass();
            EGLDisplay eGLDisplay = EGL14.EGL_NO_DISPLAY;
            EGLSurface eGLSurface = dVar.f303666b;
            if (eGLSurface != eGLDisplay) {
                EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
                EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
                EGLDisplay eGLDisplay2 = dVar.f303665a;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface2, eGLSurface2, eGLContext);
                EGL14.eglDestroySurface(eGLDisplay2, eGLSurface);
                StringBuilder sb6 = new StringBuilder("destroy eglContext: ");
                EGLContext eGLContext2 = dVar.f303667c;
                sb6.append(eGLContext2.getNativeHandle());
                m2.j("MicroMsg.GLEnvOp", sb6.toString(), null);
                EGL14.eglDestroyContext(eGLDisplay2, eGLContext2);
                EGL14.eglReleaseThread();
                EGL14.eglTerminate(eGLDisplay2);
            }
        }
        this.f260209n = null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m2.j(this.f260203e, "close", null);
        C();
    }

    @Override // kotlinx.coroutines.o0
    public void t(l context, Runnable block) {
        o.g(context, "context");
        o.g(block, "block");
        if (o.b(A(), Thread.currentThread())) {
            block.run();
            return;
        }
        Handler handlerZ = this.f260204f ? z() : null;
        if (handlerZ != null) {
            handlerZ.post(block);
            return;
        }
        ReentrantReadWriteLock.ReadLock lock = this.f260205g.readLock();
        lock.lock();
        try {
            if (this.f260204f) {
                m2.j(this.f260203e, "direct dispatch in lock scope", null);
                z().post(block);
            } else {
                m2.j(this.f260203e, "enqueue block", null);
                this.f260208m.add(block);
            }
        } finally {
            lock.unlock();
        }
    }

    public final Handler z() {
        return (Handler) ((n) this.f260207i).getValue();
    }
}
