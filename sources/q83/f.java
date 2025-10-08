package q83;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import com.tencent.mm.sdk.platformtools.m2;
import um0.h;

/* loaded from: classes13.dex */
public final class f implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f333679d;

    public f(g gVar) {
        this.f333679d = gVar;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f333679d.f333690k = true;
        g gVar = this.f333679d;
        synchronized (gVar) {
            try {
                if (gVar.f333690k) {
                    gVar.f333690k = false;
                    try {
                        SurfaceTexture surfaceTexture2 = gVar.f333686g;
                        if (surfaceTexture2 != null) {
                            surfaceTexture2.updateTexImage();
                        }
                    } catch (Exception unused) {
                        m2.j("MicroMsg.ScreenProjectCanvasRendererMgr", "render Image update", null);
                    }
                }
                rm0.c cVar = gVar.f333685f;
                if (cVar != null) {
                    cVar.o();
                }
                h hVar = gVar.f333689j;
                if (hVar != null) {
                    EGL14.eglSwapBuffers(hVar.f374256a, hVar.f374257b);
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.ScreenProjectCanvasRendererMgr", "render error in " + e16, null);
            }
        }
    }
}
