package qi2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class f1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f337314d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(i1 i1Var, Continuation continuation) {
        super(2, continuation);
        this.f337314d = i1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f1(this.f337314d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f1 f1Var = (f1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        f1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        l1 l1Var = this.f337314d.f337338c;
        if (l1Var != null) {
            l1Var.d().f(false);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }
}
