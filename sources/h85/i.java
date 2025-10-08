package h85;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes13.dex */
public final class i extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f259940d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(g gVar, Continuation continuation) {
        super(2, continuation);
        this.f259940d = gVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f259940d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i iVar = (i) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        iVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        n85.c.f309425a.a("MicroMsg.MTR.RenderTargetHolder", "release surface " + this.f259940d, new Object[0]);
        g gVar = this.f259940d;
        EGLSurface eGLSurface = gVar.f259937c;
        if (eGLSurface != null) {
            EGLDisplay eGLDisplay = gVar.f259938d;
            if (eGLSurface == null) {
                eGLSurface = EGL14.EGL_NO_SURFACE;
            }
            EGL14.eglDestroySurface(eGLDisplay, eGLSurface);
            g gVar2 = this.f259940d;
            gVar2.f259937c = EGL14.EGL_NO_SURFACE;
            gVar2.f259939e = false;
        }
        return f0.f319900a;
    }
}
