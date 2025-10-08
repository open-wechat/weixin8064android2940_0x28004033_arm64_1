package m31;

import android.opengl.EGLContext;

/* loaded from: classes6.dex */
public interface u extends hn0.r {
    pm0.c getAbsSurfaceRenderer();

    EGLContext getEGLContext();

    int getPreviewTextureId();

    int getSurfaceHeight();

    int getSurfaceWidth();

    boolean isAvailable();

    void setOnSurfaceTextureAvailableDelegate(t tVar);

    void setOnTextureDrawFinishDelegate(di5.l lVar);

    void setPreviewRenderer(pm0.c cVar);
}
