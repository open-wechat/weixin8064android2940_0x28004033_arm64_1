package b83;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class i extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f13057d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(c cVar, Continuation continuation) {
        super(2, continuation);
        this.f13057d = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f13057d, continuation);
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
        m2.o("MicroMsg.MTR.RenderTargetHolder", "release surface " + this.f13057d, new Object[0]);
        c cVar = this.f13057d;
        EGLSurface eGLSurface = cVar.f13045c;
        if (eGLSurface != null) {
            EGLDisplay eGLDisplay = cVar.f13046d;
            if (eGLSurface == null) {
                eGLSurface = EGL14.EGL_NO_SURFACE;
            }
            EGL14.eglDestroySurface(eGLDisplay, eGLSurface);
            c cVar2 = this.f13057d;
            cVar2.f13045c = EGL14.EGL_NO_SURFACE;
            cVar2.f13047e = false;
        }
        return f0.f319900a;
    }
}
