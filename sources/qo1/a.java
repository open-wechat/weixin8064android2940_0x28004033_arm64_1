package qo1;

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

    /* renamed from: o, reason: collision with root package name */
    public static int f338342o;

    /* renamed from: d, reason: collision with root package name */
    public final BlockingQueue f338343d;

    /* renamed from: e, reason: collision with root package name */
    public final EGLContext f338344e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.l f338345f;

    /* renamed from: g, reason: collision with root package name */
    public final long f338346g;

    /* renamed from: h, reason: collision with root package name */
    public volatile boolean f338347h;

    /* renamed from: i, reason: collision with root package name */
    public final int f338348i;

    /* renamed from: m, reason: collision with root package name */
    public final String f338349m;

    /* renamed from: n, reason: collision with root package name */
    public um0.h f338350n;

    public a(BlockingQueue workerQueue, EGLContext sharedEGLContext, di5.l onComplete, long j16) {
        o.g(workerQueue, "workerQueue");
        o.g(sharedEGLContext, "sharedEGLContext");
        o.g(onComplete, "onComplete");
        this.f338343d = workerQueue;
        this.f338344e = sharedEGLContext;
        this.f338345f = onComplete;
        this.f338346g = j16;
        this.f338347h = true;
        int i16 = f338342o;
        f338342o = i16 + 1;
        this.f338348i = i16;
        this.f338349m = "MicroMsg.MTR.GLEnvironmentRunnable-" + i16;
    }

    @Override // java.lang.Runnable
    public void run() throws SecurityException, IllegalArgumentException {
        Object objM311constructorimpl;
        String str;
        String str2;
        f0 f0Var;
        m2.j(this.f338349m, "start run, shareContext " + this.f338344e, null);
        if (Build.VERSION.SDK_INT >= 28) {
            Process.setThreadPriority(-10);
        } else {
            Process.setThreadPriority(-1);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(um0.i.f374260a.k(null, null, 1, 1, this.f338344e));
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
            m2.j(this.f338349m, "eglMakeCurrent", null);
        } else {
            m2.e(this.f338349m, "create gl environment error", null);
            this.f338347h = false;
            hVar = null;
        }
        this.f338350n = hVar;
        try {
            try {
                m2.j(this.f338349m, "enter loop " + this.f338348i, null);
                while (this.f338347h) {
                    long j16 = this.f338346g;
                    Runnable runnable = j16 > 0 ? (Runnable) this.f338343d.poll(j16, TimeUnit.MILLISECONDS) : (Runnable) this.f338343d.take();
                    if (runnable != null) {
                        runnable.run();
                        f0Var = f0.f319900a;
                    } else {
                        f0Var = null;
                    }
                    if (f0Var == null) {
                        this.f338347h = false;
                        m2.s(this.f338349m, "timeout, quit", null);
                    }
                }
                m2.j(this.f338349m, "quit loop " + this.f338348i, null);
                this.f338345f.invoke(this);
                str = this.f338349m;
                str2 = "release gl environment " + this.f338348i;
            } catch (InterruptedException e16) {
                m2.s(this.f338349m, "on interrupt " + this.f338348i + ' ' + e16 + ' ', null);
                this.f338345f.invoke(this);
                str = this.f338349m;
                str2 = "release gl environment " + this.f338348i;
            }
            m2.j(str, str2, null);
            um0.i.f374260a.s(this.f338350n);
        } catch (Throwable th7) {
            this.f338345f.invoke(this);
            m2.j(this.f338349m, "release gl environment " + this.f338348i, null);
            um0.i.f374260a.s(this.f338350n);
            throw th7;
        }
    }
}
