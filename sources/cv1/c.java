package cv1;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.os.HandlerThread;
import oh5.f0;

/* loaded from: classes13.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f206388d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar) {
        super(0);
        this.f206388d = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        g gVar = this.f206388d;
        pm0.c.o(gVar.f206395d, false, 1, null);
        um0.h hVar = gVar.f206397f;
        if (hVar != null) {
            EGL14.eglDestroyContext(hVar.f374256a, hVar.f374258c);
            EGL14.eglDestroySurface(hVar.f374256a, hVar.f374257b);
            SurfaceTexture surfaceTexture = gVar.f206398g;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
            HandlerThread handlerThread = gVar.f206400i;
            if (handlerThread != null) {
                handlerThread.quit();
            }
            gVar.f206400i = null;
            gVar.f206401m = null;
        }
        return f0.f319900a;
    }
}
