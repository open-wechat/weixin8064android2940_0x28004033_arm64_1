package lp;

import com.tencent.mm.dynamicbackground.model.DynamicBackgroundNative;
import com.tencent.mm.dynamicbackground.view.DynamicBackgroundGLSurfaceView;

/* loaded from: classes9.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DynamicBackgroundGLSurfaceView f298969d;

    public h(DynamicBackgroundGLSurfaceView dynamicBackgroundGLSurfaceView, g gVar) {
        this.f298969d = dynamicBackgroundGLSurfaceView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar = this.f298969d.f61782t;
        if (fVar != null) {
            try {
                kp.h.b("MicroMsg.DynamicBgSurfaceView", "alvinluo NativeRender release", new Object[0]);
                DynamicBackgroundNative dynamicBackgroundNative = fVar.f298956a;
                if (dynamicBackgroundNative != null) {
                    dynamicBackgroundNative.a();
                }
                fVar.f298960e = null;
                kp.h.b("MicroMsg.DynamicBgSurfaceView", "alvinluo SurfaceView reset and nativeRelease", new Object[0]);
                fVar.f298958c = 0;
                fVar.f298959d = 0;
                fVar.f298967l = false;
                fVar.f298961f = false;
                fVar.f298963h = false;
                fVar.f298962g = false;
            } catch (Throwable th6) {
                kp.h.c("MicroMsg.DynamicBgSurfaceView", th6, "alvinluo nativeRelease exception", new Object[0]);
            }
        }
    }
}
