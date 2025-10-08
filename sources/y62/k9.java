package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class k9 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ l9 f431096d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9(l9 l9Var, Continuation continuation) {
        super(2, continuation);
        this.f431096d = l9Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k9(this.f431096d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k9 k9Var = (k9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        k9Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        l9.N3(this.f431096d, "onViewMount");
        return oh5.f0.f319900a;
    }
}
