package qm0;

import android.opengl.GLSurfaceView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public final class b implements GLSurfaceView.EGLContextFactory {
    @Override // android.opengl.GLSurfaceView.EGLContextFactory
    public EGLContext createContext(EGL10 egl, EGLDisplay display, EGLConfig eglConfig) {
        o.g(egl, "egl");
        o.g(display, "display");
        o.g(eglConfig, "eglConfig");
        m2.s("MicroMsg.RenderContextFactory", "creating OpenGL ES 2.0 context", null);
        EGLContext eGLContextEglCreateContext = egl.eglCreateContext(display, eglConfig, EGL10.EGL_NO_CONTEXT, new int[]{12440, r4.H("mmkv_gl_key").n("support_egl_context_client_version", 3), 12344});
        o.f(eGLContextEglCreateContext, "eglCreateContext(...)");
        return eGLContextEglCreateContext;
    }

    @Override // android.opengl.GLSurfaceView.EGLContextFactory
    public void destroyContext(EGL10 egl, EGLDisplay display, EGLContext context) {
        o.g(egl, "egl");
        o.g(display, "display");
        o.g(context, "context");
        m2.s("MicroMsg.RenderContextFactory", "destroyContext OpenGL ES 2.0 Context", null);
        egl.eglDestroyContext(display, context);
    }
}
