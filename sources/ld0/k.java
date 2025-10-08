package ld0;

import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.HandlerThread;
import io.flutter.Log;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes13.dex */
public final class k extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f297525d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(n nVar) {
        super(0);
        this.f297525d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        n nVar = this.f297525d;
        nVar.getClass();
        Log.i("FlutterPreRenderOffscreenEGLSurface", "do release");
        a aVar = nVar.f297532e;
        if (aVar != null) {
            GLES20.glDeleteTextures(1, new int[]{nVar.f297533f}, 0);
            if (aVar.f297487b != EGL14.EGL_NO_DISPLAY) {
                EGLDisplay eGLDisplay = aVar.f297486a;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
                EGL14.eglDestroySurface(aVar.f297486a, aVar.f297487b);
                Log.i("PreRenderGLUtil", "destroy eglContext: " + aVar.f297488c.getNativeHandle());
                EGL14.eglDestroyContext(aVar.f297486a, aVar.f297488c);
                EGL14.eglReleaseThread();
                EGL14.eglTerminate(aVar.f297486a);
            }
            EGLDisplay EGL_NO_DISPLAY = EGL14.EGL_NO_DISPLAY;
            kotlin.jvm.internal.o.f(EGL_NO_DISPLAY, "EGL_NO_DISPLAY");
            aVar.f297486a = EGL_NO_DISPLAY;
            EGLContext EGL_NO_CONTEXT = EGL14.EGL_NO_CONTEXT;
            kotlin.jvm.internal.o.f(EGL_NO_CONTEXT, "EGL_NO_CONTEXT");
            aVar.f297488c = EGL_NO_CONTEXT;
            aVar.f297487b = EGL14.EGL_NO_SURFACE;
            HandlerThread handlerThread = nVar.f297531d;
            if (handlerThread != null) {
                handlerThread.quitSafely();
            }
            nVar.f297530c = null;
            nVar.f297531d = null;
        }
        return f0.f319900a;
    }
}
