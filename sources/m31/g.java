package m31;

import android.opengl.EGL14;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f302153d;

    public g(h hVar) {
        this.f302153d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = this.f302153d;
        m2.j("MicroMsg.CameraPreviewGLTextureView", "hy: onSurfaceTextureDestroyed in thread! can preview: %b", Boolean.valueOf(hVar.f302160p.get()));
        try {
            if (hVar.f302160p.get()) {
                h.a(hVar, hVar.f302159o.b());
                hVar.f302160p.getAndSet(false);
                pm0.c cVar = hVar.f302158n;
                if (cVar != null) {
                    cVar.n(false);
                } else {
                    m2.s("MicroMsg.CameraPreviewGLTextureView", "hy: no renderer!", null);
                }
                um0.h hVar2 = hVar.f302155h;
                if (hVar2 != null) {
                    EGL14.eglDestroyContext(hVar2.f374256a, hVar2.f374258c);
                    um0.h hVar3 = hVar.f302155h;
                    EGL14.eglDestroySurface(hVar3.f374256a, hVar3.f374257b);
                    hVar.f302154g.release();
                }
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.CameraPreviewGLTextureView", th6, "hy: error in surface destroy!!", new Object[0]);
        }
    }
}
