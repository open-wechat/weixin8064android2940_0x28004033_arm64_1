package x73;

import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Build;
import android.os.Process;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import oh5.f0;

/* loaded from: classes13.dex */
public final class a implements Runnable {

    /* renamed from: o */
    public static int f421244o;

    /* renamed from: d */
    public final BlockingQueue f421245d;

    /* renamed from: e */
    public final EGLContext f421246e;

    /* renamed from: f */
    public final di5.l f421247f;

    /* renamed from: g */
    public final long f421248g;

    /* renamed from: h */
    public volatile boolean f421249h;

    /* renamed from: i */
    public final int f421250i;

    /* renamed from: m */
    public final String f421251m;

    /* renamed from: n */
    public um0.h f421252n;

    public a(BlockingQueue workerQueue, EGLContext sharedEGLContext, di5.l onComplete, long j16) {
        o.g(workerQueue, "workerQueue");
        o.g(sharedEGLContext, "sharedEGLContext");
        o.g(onComplete, "onComplete");
        this.f421245d = workerQueue;
        this.f421246e = sharedEGLContext;
        this.f421247f = onComplete;
        this.f421248g = j16;
        this.f421249h = true;
        int i16 = f421244o;
        f421244o = i16 + 1;
        this.f421250i = i16;
        this.f421251m = "MicroMsg.MTR.GLEnvironmentRunnable-" + i16;
    }

    @Override // java.lang.Runnable
    public void run() throws SecurityException, IllegalArgumentException {
        Object objM311constructorimpl;
        String str;
        String str2;
        f0 f0Var;
        m2.j(this.f421251m, "start run, shareContext " + this.f421246e, null);
        if (Build.VERSION.SDK_INT >= 28) {
            Process.setThreadPriority(-10);
        } else {
            Process.setThreadPriority(-1);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(um0.i.f374260a.k(null, null, 1, 1, this.f421246e));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            objM311constructorimpl = null;
        }
        um0.h hVar = (um0.h) objM311constructorimpl;
        if (hVar != null) {
            EGLDisplay eGLDisplay = hVar.f374256a;
            EGLSurface eGLSurface = hVar.f374257b;
            EGLSurface eGLSurface2 = eGLSurface == null ? EGL14.EGL_NO_SURFACE : eGLSurface;
            if (eGLSurface == null) {
                eGLSurface = EGL14.EGL_NO_SURFACE;
            }
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface2, eGLSurface, hVar.f374258c);
            m2.j(this.f421251m, "eglMakeCurrent", null);
        } else {
            m2.e(this.f421251m, "create gl environment error", null);
            this.f421249h = false;
            hVar = null;
        }
        this.f421252n = hVar;
        try {
            try {
                m2.j(this.f421251m, "enter loop " + this.f421250i, null);
                while (this.f421249h) {
                    long j16 = this.f421248g;
                    Runnable runnable = j16 > 0 ? (Runnable) this.f421245d.poll(j16, TimeUnit.MILLISECONDS) : (Runnable) this.f421245d.take();
                    if (runnable != null) {
                        runnable.run();
                        f0Var = f0.f319900a;
                    } else {
                        f0Var = null;
                    }
                    if (f0Var == null) {
                        this.f421249h = false;
                        m2.s(this.f421251m, "timeout, quit", null);
                    }
                }
                m2.j(this.f421251m, "quit loop " + this.f421250i, null);
                this.f421247f.invoke(this);
                str = this.f421251m;
                str2 = "release gl environment " + this.f421250i;
            } catch (InterruptedException e16) {
                m2.s(this.f421251m, "on interrupt " + this.f421250i + ' ' + e16 + ' ', null);
                this.f421247f.invoke(this);
                str = this.f421251m;
                str2 = "release gl environment " + this.f421250i;
            }
            m2.j(str, str2, null);
            um0.i.f374260a.s(this.f421252n);
        } catch (Throwable th7) {
            this.f421247f.invoke(this);
            m2.j(this.f421251m, "release gl environment " + this.f421250i, null);
            um0.i.f374260a.s(this.f421252n);
            throw th7;
        }
    }
}
