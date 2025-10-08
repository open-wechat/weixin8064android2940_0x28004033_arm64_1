package m31;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLExt;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Objects;

/* loaded from: classes13.dex */
public class d0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f0 f302138d;

    public d0(f0 f0Var) {
        this.f302138d = f0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        f0 f0Var = this.f302138d;
        try {
            if (f0Var.f302148i.f328727s) {
                SurfaceTexture surfaceTextureB = f0Var.f302149m.b();
                Objects.requireNonNull(surfaceTextureB);
                surfaceTextureB.updateTexImage();
                f0Var.f302148i.onDrawFrame(null);
            } else {
                m2.s("MicroMsg.GameRecordableSurfaceView.RecordableImp", "hy: renderer already released!", null);
            }
            if (!f0Var.f302150n.get()) {
                m2.s("MicroMsg.GameRecordableSurfaceView.RecordableImp", "hy: can not render because already destroyed", null);
                return;
            }
            um0.h hVar = f0Var.f302147h;
            if (hVar != null) {
                EGLExt.eglPresentationTimeANDROID(hVar.f374256a, hVar.f374257b, System.nanoTime());
                um0.h hVar2 = f0Var.f302147h;
                EGL14.eglSwapBuffers(hVar2.f374256a, hVar2.f374257b);
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.GameRecordableSurfaceView.RecordableImp", th6, "hy: encounter exception! gl get error: %d", Integer.valueOf(EGL14.eglGetError()));
            ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(808L, 2L, 1L, true);
        }
    }
}
