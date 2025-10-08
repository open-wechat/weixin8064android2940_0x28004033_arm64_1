package ql0;

import android.graphics.SurfaceTexture;
import android.os.HandlerThread;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f337934d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f337935e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x f337936f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(x xVar, Continuation continuation) {
        super(2, continuation);
        this.f337936f = xVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        h hVar = new h(this.f337936f, continuation);
        hVar.f337935e = obj;
        return hVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        x0 x0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f337934d;
        x xVar = this.f337936f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var2 = (x0) this.f337935e;
            cm0.p pVar = xVar.f337973n;
            this.f337935e = x0Var2;
            this.f337934d = 1;
            if (pVar.j(this) == aVar) {
                return aVar;
            }
            x0Var = x0Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            x0Var = (x0) this.f337935e;
            ResultKt.throwOnFailure(obj);
        }
        lm0.c cVar = xVar.f337969g;
        if (cVar != null) {
            cVar.close();
        }
        um0.i.f374260a.s(xVar.f337974o);
        xVar.f337974o = null;
        xVar.f337968f = null;
        HandlerThread handlerThread = xVar.f337967e;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        xVar.f337967e = null;
        SurfaceTexture surfaceTexture = xVar.f337970h;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        xVar.f337970h = null;
        Surface surface = xVar.f337971i;
        if (surface != null) {
            surface.release();
        }
        xVar.f337971i = null;
        x0 x0Var3 = xVar.f337975p;
        if (x0Var3 != null) {
            y0.c(x0Var3, null);
        }
        xVar.f337975p = null;
        m2.j("MicroMsg.Camera.GLEnvBuilder", "destroyGLEnv finish hash:" + x0Var.hashCode(), null);
        return f0.f319900a;
    }
}
