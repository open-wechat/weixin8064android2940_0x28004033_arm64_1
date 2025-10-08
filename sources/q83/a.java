package q83;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;
import oh5.n;
import um0.h;
import um0.i;

/* loaded from: classes13.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ g f333674d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar) {
        super(0);
        this.f333674d = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        um0.g gVar = i.f374260a;
        g gVar2 = this.f333674d;
        gVar2.f333689j = gVar.j(gVar2.f333680a, gVar2.f333681b, EGL14.EGL_NO_CONTEXT);
        rm0.c cVar = new rm0.c(gVar2.f333680a, gVar2.f333681b, 0, 0, 0, 0, 60, null);
        gVar2.f333685f = cVar;
        cVar.f346950t = new e(gVar2);
        oh5.g gVar3 = gVar2.f333691l;
        lm0.c cVar2 = (lm0.c) ((n) gVar3).getValue();
        rm0.c cVar3 = gVar2.f333685f;
        if (cVar3 != null) {
            cVar3.H = ((lm0.c) ((n) gVar3).getValue()).f298746e;
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(cVar2.f298746e);
        gVar2.f333686g = surfaceTexture;
        surfaceTexture.setDefaultBufferSize(gVar2.f333680a, gVar2.f333681b);
        SurfaceTexture surfaceTexture2 = gVar2.f333686g;
        if (surfaceTexture2 != null) {
            surfaceTexture2.setOnFrameAvailableListener(new f(gVar2));
        }
        gVar2.f333688i = new Surface(gVar2.f333686g);
        h hVar = gVar2.f333689j;
        if (hVar != null) {
            EGLDisplay eGLDisplay = hVar.f374256a;
            EGLSurface eGLSurface = hVar.f374257b;
            if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, hVar.f374258c)) {
                m2.e("MicroMsg.ScreenProjectCanvasRendererMgr", "makeEGLCurrent failed ", null);
            }
        }
        gVar2.f333682c.invoke(gVar2);
        return f0.f319900a;
    }
}
