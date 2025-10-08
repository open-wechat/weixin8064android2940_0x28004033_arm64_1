package e85;

import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.HandlerThread;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes13.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e f219794d;

    /* renamed from: e */
    public final /* synthetic */ EGLContext f219795e;

    public a(e eVar, EGLContext eGLContext) {
        this.f219794d = eVar;
        this.f219795e = eGLContext;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object objM311constructorimpl;
        e eVar = this.f219794d;
        EGLContext eGLContext = this.f219795e;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(l85.c.f296746a.f(null, null, 1, 1, eGLContext));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        l85.d dVar = null;
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            objM311constructorimpl = null;
        }
        l85.d dVar2 = (l85.d) objM311constructorimpl;
        int i16 = 0;
        if (dVar2 != null) {
            e eVar2 = this.f219794d;
            EGLDisplay eGLDisplay = dVar2.f296748a;
            EGLSurface eGLSurface = dVar2.f296749b;
            EGLSurface eGLSurface2 = eGLSurface == null ? EGL14.EGL_NO_SURFACE : eGLSurface;
            if (eGLSurface == null) {
                eGLSurface = EGL14.EGL_NO_SURFACE;
            }
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface2, eGLSurface, dVar2.f296750c);
            String tag = eVar2.f219801e;
            o.g(tag, "tag");
            n85.c.f309425a.i(tag, "eglMakeCurrent", new Object[0]);
            ReentrantReadWriteLock reentrantReadWriteLock = eVar2.f219803g;
            ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
            int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
            for (int i17 = 0; i17 < readHoldCount; i17++) {
                lock.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                eVar2.f219802f = true;
                while (!eVar2.f219806m.isEmpty()) {
                    Runnable runnable = (Runnable) eVar2.f219806m.poll();
                    if (runnable != null) {
                        eVar2.z().post(runnable);
                    }
                }
                while (i16 < readHoldCount) {
                    lock.lock();
                    i16++;
                }
                writeLock.unlock();
                dVar = dVar2;
            } catch (Throwable th7) {
                while (i16 < readHoldCount) {
                    lock.lock();
                    i16++;
                }
                writeLock.unlock();
                throw th7;
            }
        } else {
            e eVar3 = this.f219794d;
            eVar3.z().post(new b(eVar3));
            ((HandlerThread) ((n) eVar3.f219804h).getValue()).quitSafely();
            String tag2 = eVar3.f219801e;
            o.g(tag2, "tag");
            n85.c.f309425a.e(tag2, "create gl environment error", new Object[0]);
        }
        eVar.f219807n = dVar;
    }
}
