package cm0;

import android.opengl.EGL14;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes13.dex */
public final class m extends vh5.l implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ p f25086d;

    /* renamed from: e */
    public final /* synthetic */ lm0.c f25087e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(p pVar, lm0.c cVar, Continuation continuation) {
        super(1, continuation);
        this.f25086d = pVar;
        this.f25087e = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new m(this.f25086d, this.f25087e, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m mVar = (m) create((Continuation) obj);
        f0 f0Var = f0.f319900a;
        mVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        p pVar = this.f25086d;
        lm0.c cVar = this.f25087e;
        pVar.f25104o = cVar;
        rm0.a aVar2 = pVar.f25101i;
        if (aVar2 != null) {
            aVar2.w(cVar.f298751m, cVar.f298752n);
        }
        p pVar2 = this.f25086d;
        rm0.a aVar3 = pVar2.f25101i;
        if (aVar3 != null) {
            aVar3.u(pVar2.f25097e.f4314a.f4312a, this.f25086d.f25097e.f4314a.f4313b);
        }
        rm0.a aVar4 = this.f25086d.f25101i;
        if (aVar4 != null) {
            ((rm0.e) aVar4).H = this.f25087e.f298746e;
        }
        if (aVar4 != null) {
            aVar4.o();
        }
        um0.h hVar = this.f25086d.f25098f;
        if (hVar != null) {
            EGL14.eglSwapBuffers(hVar.f374256a, hVar.f374257b);
        }
        return f0.f319900a;
    }
}
