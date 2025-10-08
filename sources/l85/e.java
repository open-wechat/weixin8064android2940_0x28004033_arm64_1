package l85;

import android.graphics.SurfaceTexture;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.view.Surface;

/* loaded from: classes13.dex */
public interface e {
    EGLSurface a(EGLDisplay eGLDisplay, Object obj);

    boolean b(EGLDisplay eGLDisplay, EGLSurface eGLSurface);

    void c(d dVar);

    int d(String str, String str2);

    f e(boolean z16);

    d f(Surface surface, SurfaceTexture surfaceTexture, int i16, int i17, EGLContext eGLContext);
}
