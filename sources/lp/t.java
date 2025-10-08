package lp;

import android.util.Log;
import com.tencent.mm.dynamicbackground.model.DynamicBackgroundNative;
import com.tencent.mm.dynamicbackground.view.GameGLSurfaceView;

/* loaded from: classes9.dex */
public class t {
    public t(i iVar) {
    }

    public synchronized void a(s sVar) {
        kp.h.b("MicroMsg.GLThread", "exiting tid=" + sVar.getId(), new Object[0]);
        GameGLSurfaceView gameGLSurfaceView = (GameGLSurfaceView) sVar.C.get();
        if (gameGLSurfaceView != null) {
            f fVar = (f) gameGLSurfaceView.f61787g;
            fVar.getClass();
            kp.h.b("MicroMsg.DynamicBgSurfaceView", "alvinluo DynamicBackgroundSurfaceView.Renderer onDestroy", new Object[0]);
            try {
                DynamicBackgroundNative dynamicBackgroundNative = fVar.f298956a;
                if (dynamicBackgroundNative != null) {
                    dynamicBackgroundNative.a();
                }
            } catch (Throwable th6) {
                kp.h.c("MicroMsg.DynamicBgSurfaceView", th6, "alvinluo nativeRelease exception", new Object[0]);
            }
        }
        kp.h.b("MicroMsg.GLThread", "onFinalize:view = null", new Object[0]);
        q qVar = sVar.B;
        qVar.getClass();
        kp.h.d("MicroMsg.GLThread", "destroySurface()  tid=" + Thread.currentThread().getId(), new Object[0]);
        qVar.b();
        if (sVar.f299000r) {
            sVar.f299000r = false;
            sVar.f299001s = false;
        }
        sVar.d();
        try {
            sVar.B.c();
        } catch (Throwable th7) {
            kp.h.a("GLThreadManager", "alvinluo GLThread#threadExiting finish stack = [%s]", Log.getStackTraceString(th7));
            if (gameGLSurfaceView != null) {
                ((f) gameGLSurfaceView.f61787g).e(th7);
            }
        }
        sVar.f298991f.quit();
        notifyAll();
    }
}
