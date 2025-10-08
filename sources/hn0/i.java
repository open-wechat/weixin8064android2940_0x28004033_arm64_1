package hn0;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLExt;
import oh5.f0;

/* loaded from: classes13.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k f263397d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar) {
        super(0);
        this.f263397d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        SurfaceTexture surfaceTextureB;
        k kVar = this.f263397d;
        in0.d dVar = kVar.f263404i;
        if (dVar != null && (surfaceTextureB = dVar.b()) != null) {
            surfaceTextureB.updateTexImage();
        }
        pm0.c cVar = kVar.f263403h;
        if (cVar != null) {
            cVar.onDrawFrame(null);
        }
        um0.h hVar = kVar.f263399d;
        if (hVar != null) {
            EGLExt.eglPresentationTimeANDROID(hVar.f374256a, hVar.f374257b, System.nanoTime());
            EGL14.eglSwapBuffers(hVar.f374256a, hVar.f374257b);
        }
        return f0.f319900a;
    }
}
