package hv1;

import android.opengl.GLES20;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import oh5.f0;
import wm4.k4;

/* loaded from: classes13.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j f265264d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(j jVar) {
        super(0);
        this.f265264d = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        j jVar = this.f265264d;
        k kVar = jVar.f265279i;
        if (kVar == null) {
            kotlin.jvm.internal.o.o("renderer");
            throw null;
        }
        m2.j("MicroMsg.EmojiCaptureMixRenderer", "release: ", null);
        lm0.c cVar = kVar.f265290f;
        if (cVar != null) {
            cVar.close();
        }
        lm0.c cVar2 = kVar.f265292h;
        if (cVar2 != null) {
            cVar2.close();
        }
        lm0.c cVar3 = kVar.B;
        if (cVar3 != null) {
            cVar3.close();
        }
        lm0.c cVar4 = kVar.C;
        if (cVar4 != null) {
            cVar4.close();
        }
        GLES20.glDeleteProgram(kVar.f265294j);
        GLES20.glDeleteProgram(kVar.f265306v);
        GLES20.glDeleteFramebuffers(1, new int[]{kVar.A}, 0);
        try {
            k4 k4Var = kVar.f265310z;
            if (k4Var != null) {
                k4Var.o();
            }
        } catch (Exception unused) {
            m2.j("MicroMsg.EmojiCaptureDetailIDKeyStat", "markSdkSegmentDestroyFailed", null);
            g0.INSTANCE.z(1012L, 47L);
        }
        EGLDisplay eGLDisplay = jVar.f265274d;
        EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
        EGL10 egl10 = jVar.f265273c;
        egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eGLContext);
        egl10.eglDestroyContext(jVar.f265274d, jVar.f265275e);
        egl10.eglDestroySurface(jVar.f265274d, jVar.f265276f);
        egl10.eglTerminate(jVar.f265274d);
        jVar.f265275e = EGL10.EGL_NO_CONTEXT;
        jVar.f265276f = EGL10.EGL_NO_SURFACE;
        jVar.f265282l.quit();
        return f0.f319900a;
    }
}
