package qo1;

import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Handler;
import android.os.HandlerThread;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes13.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f338351d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EGLContext f338352e;

    public b(f fVar, EGLContext eGLContext) {
        this.f338351d = fVar;
        this.f338352e = eGLContext;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objM311constructorimpl;
        EGLContext eGLContext = this.f338352e;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(um0.i.f374260a.k(null, null, 1, 1, eGLContext));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        um0.h hVar = null;
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            objM311constructorimpl = null;
        }
        um0.h hVar2 = (um0.h) objM311constructorimpl;
        f fVar = this.f338351d;
        if (hVar2 != null) {
            EGLDisplay eGLDisplay = hVar2.f374256a;
            EGLSurface eGLSurface = hVar2.f374257b;
            EGLSurface eGLSurface2 = eGLSurface == null ? EGL14.EGL_NO_SURFACE : eGLSurface;
            if (eGLSurface == null) {
                eGLSurface = EGL14.EGL_NO_SURFACE;
            }
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface2, eGLSurface, hVar2.f374258c);
            m2.j(fVar.f338357a, "eglMakeCurrent", null);
            hVar = hVar2;
        } else {
            ((Handler) ((oh5.n) fVar.f338360d).getValue()).post(new c(fVar));
            ((HandlerThread) ((oh5.n) fVar.f338359c).getValue()).quitSafely();
            m2.e(fVar.f338357a, "create gl environment error", null);
        }
        fVar.f338361e = hVar;
        fVar.f338358b = true;
    }
}
