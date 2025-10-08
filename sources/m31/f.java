package m31;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLExt;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Objects;

/* loaded from: classes13.dex */
public class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f302142d;

    public f(h hVar) {
        this.f302142d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = this.f302142d;
        try {
            if (hVar.f302158n.f328727s) {
                SurfaceTexture surfaceTextureB = hVar.f302159o.b();
                Objects.requireNonNull(surfaceTextureB);
                surfaceTextureB.updateTexImage();
                hVar.f302158n.onDrawFrame(null);
            } else {
                m2.s("MicroMsg.CameraPreviewGLTextureView", "hy: renderer already released!", null);
            }
            if (!hVar.f302160p.get()) {
                m2.s("MicroMsg.CameraPreviewGLTextureView", "hy: can not render because already destroyed", null);
                return;
            }
            um0.h hVar2 = hVar.f302155h;
            if (hVar2 != null) {
                EGLExt.eglPresentationTimeANDROID(hVar2.f374256a, hVar2.f374257b, System.nanoTime());
                um0.h hVar3 = hVar.f302155h;
                EGL14.eglSwapBuffers(hVar3.f374256a, hVar3.f374257b);
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.CameraPreviewGLTextureView", th6, "hy: encounter exception! gl get error: %d", Integer.valueOf(EGL14.eglGetError()));
            ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(808L, 2L, 1L, true);
        }
    }
}
