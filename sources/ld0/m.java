package ld0;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import io.flutter.Log;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes13.dex */
public final class m extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n f297527d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar) {
        super(0);
        this.f297527d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        o oVar = o.f297536a;
        n nVar = this.f297527d;
        int i17 = nVar.f297528a;
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            throw new RuntimeException("unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            throw new RuntimeException("unable to initialize EGL14");
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, o.f297537b, 0, eGLConfigArr, 0, 1, new int[1], 0);
        a aVar = null;
        o.a(oVar, "eglCreateContext RGB888+recordable ES2", null, 2, null);
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 3, 12344}, 0);
        o.a(oVar, "eglCreateContext", null, 2, null);
        Log.i("PreRenderGLUtil", "create eglContext: " + eGLContextEglCreateContext.getNativeHandle());
        if (kotlin.jvm.internal.o.b(eGLContextEglCreateContext, EGL14.EGL_NO_CONTEXT)) {
            Log.e("PreRenderGLUtil", "create EGL context failed");
        } else {
            EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplayEglGetDisplay, eGLConfigArr[0], (i17 <= 0 || (i16 = nVar.f297529b) <= 0) ? new int[]{12344} : new int[]{12375, i17, 12374, i16, 12344}, 0);
            o.a(oVar, "eglCreatePbufferSurface", null, 2, null);
            if (eGLSurfaceEglCreatePbufferSurface != null) {
                EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext);
                o.a(oVar, "eglMakeCurrent", null, 2, null);
            }
            kotlin.jvm.internal.o.d(eGLDisplayEglGetDisplay);
            aVar = new a(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext);
        }
        nVar.f297532e = aVar;
        return f0.f319900a;
    }
}
