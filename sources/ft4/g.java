package ft4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ k f233569d;

    /* renamed from: e */
    public final /* synthetic */ d f233570e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(k kVar, d dVar, Continuation continuation) {
        super(2, continuation);
        this.f233569d = kVar;
        this.f233570e = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f233569d, this.f233570e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws CloneNotSupportedException {
        g gVar = (g) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        gVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws CloneNotSupportedException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        k kVar = this.f233569d;
        a aVarC = kVar.f233577g.c();
        aVarC.f233567d = this.f233570e;
        kVar.f233578h.a(aVarC);
        kVar.f233577g = aVarC;
        kVar.f233579i.notify(aVarC.c());
        return f0.f319900a;
    }
}
