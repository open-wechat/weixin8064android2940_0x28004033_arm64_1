package h95;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Result;
import kotlin.ResultKt;
import s95.o;

/* loaded from: classes13.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e f260196d;

    /* renamed from: e */
    public final /* synthetic */ EGLContext f260197e;

    public a(e eVar, EGLContext eGLContext) {
        this.f260196d = eVar;
        this.f260197e = eGLContext;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object objM311constructorimpl;
        m95.b bVar;
        EGLDisplay eGLDisplayEglGetDisplay;
        e eVar = this.f260196d;
        EGLContext eGLContext = this.f260197e;
        int i16 = 0;
        m95.d dVar = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            m95.c cVar = m95.c.f303663a;
            bVar = (m95.b) m95.c.f303664b;
            bVar.getClass();
            m2.j("MicroMsg.GLEnvOp", "eglSetupByPbufferSurface, width:1, height:1", null);
            eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            throw new RuntimeException("unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            throw new RuntimeException("unable to initialize EGL14");
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, bVar.f303662a, 0, eGLConfigArr, 0, 1, new int[1], 0);
        m95.b.a(bVar, "eglCreateContext RGB888+recordable ES2", null, 2, null);
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfigArr[0], eGLContext, new int[]{12440, 3, 12344}, 0);
        boolean zA = m95.b.a(bVar, "eglCreateContext", null, 2, null);
        m2.j("MicroMsg.GLEnvOp", "create eglContext: " + eGLContextEglCreateContext.getNativeHandle(), null);
        if (eGLContextEglCreateContext.getNativeHandle() == 0 && !zA) {
            ((o) n0.c(o.class)).u2(2093L, 31L, 1L);
        }
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplayEglGetDisplay, eGLConfigArr[0], new int[]{12375, 1, 12374, 1, 12344}, 0);
        m95.b.a(bVar, "eglCreatePbufferSurface", null, 2, null);
        if (eGLSurfaceEglCreatePbufferSurface != null) {
            EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext);
            m95.b.a(bVar, "eglMakeCurrent", null, 2, null);
        }
        kotlin.jvm.internal.o.d(eGLDisplayEglGetDisplay);
        objM311constructorimpl = Result.m311constructorimpl(new m95.d(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext));
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            objM311constructorimpl = null;
        }
        m95.d dVar2 = (m95.d) objM311constructorimpl;
        if (dVar2 != null) {
            e eVar2 = this.f260196d;
            EGLDisplay eGLDisplay = dVar2.f303665a;
            EGLSurface eGLSurface = dVar2.f303666b;
            EGLSurface eGLSurface2 = eGLSurface == null ? EGL14.EGL_NO_SURFACE : eGLSurface;
            if (eGLSurface == null) {
                eGLSurface = EGL14.EGL_NO_SURFACE;
            }
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface2, eGLSurface, dVar2.f303667c);
            m2.j(eVar2.f260203e, "eglMakeCurrent", null);
            ReentrantReadWriteLock reentrantReadWriteLock = eVar2.f260205g;
            ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
            int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
            for (int i17 = 0; i17 < readHoldCount; i17++) {
                lock.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                eVar2.f260204f = true;
                while (!eVar2.f260208m.isEmpty()) {
                    Runnable runnable = (Runnable) eVar2.f260208m.poll();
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
            e eVar3 = this.f260196d;
            eVar3.C();
            m2.e(eVar3.f260203e, "create gl environment error", null);
        }
        eVar.f260209n = dVar;
    }
}
