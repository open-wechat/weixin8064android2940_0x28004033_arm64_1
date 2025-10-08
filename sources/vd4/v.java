package vd4;

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ c0 f381135d;

    /* renamed from: e */
    public final /* synthetic */ q f381136e;

    /* renamed from: f */
    public final /* synthetic */ di5.l f381137f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(c0 c0Var, q qVar, di5.l lVar) {
        super(0);
        this.f381135d = c0Var;
        this.f381136e = qVar;
        this.f381137f = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        um0.h hVar = this.f381135d.f380986d;
        if (hVar != null) {
            StringBuilder sb6 = new StringBuilder("releaseSurface:");
            q qVar = this.f381136e;
            Object obj = qVar.f381114b;
            sb6.append(obj != null ? obj.hashCode() : 0);
            sb6.append(", ");
            sb6.append(qVar.a().hashCode());
            m2.j("MicroMsg.PboSurfaceRender", sb6.toString(), null);
            um0.g gVar = um0.i.f374260a;
            EGLSurface eGLSurfaceA = qVar.a();
            m2.j("MicroMsg.GLEnvironmentUtil", "eglUnbindSurface", null);
            EGL14.eglDestroySurface(hVar.f374256a, eGLSurfaceA);
            EGLSurface EGL_NO_SURFACE = EGL14.EGL_NO_SURFACE;
            kotlin.jvm.internal.o.f(EGL_NO_SURFACE, "EGL_NO_SURFACE");
            qVar.f381115c = EGL_NO_SURFACE;
            di5.l lVar = this.f381137f;
            if (lVar != null) {
                lVar.invoke(qVar);
            }
        }
        return oh5.f0.f319900a;
    }
}
