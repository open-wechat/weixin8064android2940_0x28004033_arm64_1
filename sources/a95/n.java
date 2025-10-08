package a95;

import android.graphics.SurfaceTexture;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f1893d;

    /* renamed from: e */
    public final /* synthetic */ r f1894e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(r rVar, Continuation continuation) {
        super(2, continuation);
        this.f1894e = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f1894e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objF;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f1893d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            r rVar = this.f1894e;
            if (rVar.f1923b == null) {
                m2.j("MicroMsg.VoIPMPRenderController", "getCameraSurfaceTexture failed", null);
                rVar.f1930i = 4;
                ((s95.o) bv4.n0.c(s95.o.class)).u2(2093L, 29L, 1L);
            }
            a1 a1Var = rVar.f1923b;
            if (a1Var == null) {
                return null;
            }
            this.f1893d = 1;
            objF = a1Var.f("camera", 134217728, (h95.e) a1Var.f1814d.f236924g.getValue(), c0.f1843d, this);
            if (objF == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objF = obj;
        }
        return (SurfaceTexture) objF;
    }
}
