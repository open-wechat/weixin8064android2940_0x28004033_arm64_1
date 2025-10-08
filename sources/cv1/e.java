package cv1;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLExt;
import oh5.f0;

/* loaded from: classes13.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f206392d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f206393e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, long j16) {
        super(0);
        this.f206392d = gVar;
        this.f206393e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        SurfaceTexture surfaceTexture;
        g gVar = this.f206392d;
        hv1.n nVar = gVar.f206395d;
        synchronized (nVar) {
            surfaceTexture = nVar.f328717i;
        }
        if (surfaceTexture != null) {
            surfaceTexture.updateTexImage();
        }
        gVar.f206395d.onDrawFrame(null);
        um0.h hVar = gVar.f206397f;
        if (hVar != null) {
            EGLExt.eglPresentationTimeANDROID(hVar.f374256a, hVar.f374257b, this.f206393e);
            EGL14.eglSwapBuffers(hVar.f374256a, hVar.f374257b);
        }
        di5.a aVar = gVar.f206403o;
        if (aVar != null) {
            aVar.invoke();
        }
        return f0.f319900a;
    }
}
