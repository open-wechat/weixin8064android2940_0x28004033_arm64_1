package uo1;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes13.dex */
public final class d extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f374633d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(b bVar, Continuation continuation) {
        super(2, continuation);
        this.f374633d = bVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f374633d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d dVar = (d) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        dVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.o("MicroMsg.MTR.RenderTargetHolder", "release surface " + this.f374633d, new Object[0]);
        b bVar = this.f374633d;
        EGLSurface eGLSurface = bVar.f374630c;
        if (eGLSurface != null) {
            EGLDisplay eGLDisplay = bVar.f374631d;
            if (eGLSurface == null) {
                eGLSurface = EGL14.EGL_NO_SURFACE;
            }
            EGL14.eglDestroySurface(eGLDisplay, eGLSurface);
            b bVar2 = this.f374633d;
            bVar2.f374630c = EGL14.EGL_NO_SURFACE;
            bVar2.f374632e = false;
        }
        return f0.f319900a;
    }
}
