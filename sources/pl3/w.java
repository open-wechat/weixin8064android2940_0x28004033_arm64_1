package pl3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ x f328325d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(x xVar, Continuation continuation) {
        super(2, continuation);
        this.f328325d = xVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f328325d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        w wVar = (w) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        wVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ft4.f fVarD3;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        x xVar = this.f328325d;
        ft4.f fVarD32 = xVar.D3();
        if (fVarD32 != null && ((o0) fVarD32.getState()) != null && (fVarD3 = xVar.D3()) != null) {
            fVarD3.v(new e0(i.f328217j.a()));
        }
        return oh5.f0.f319900a;
    }
}
