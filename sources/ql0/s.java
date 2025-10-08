package ql0;

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ x f337955d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(x xVar, Continuation continuation) {
        super(2, continuation);
        this.f337955d = xVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f337955d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s sVar = (s) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        sVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.j("MicroMsg.Camera.GLEnvBuilder", "unbindSurface", null);
        um0.g gVar = um0.i.f374260a;
        x xVar = this.f337955d;
        um0.h hVar = xVar.f337974o;
        EGLSurface EGL_NO_SURFACE = EGL14.EGL_NO_SURFACE;
        kotlin.jvm.internal.o.f(EGL_NO_SURFACE, "EGL_NO_SURFACE");
        gVar.n(hVar, EGL_NO_SURFACE);
        xVar.f337980u = false;
        m2.j("MicroMsg.Camera.GLEnvBuilder", "unbindSurface finish", null);
        return f0.f319900a;
    }
}
