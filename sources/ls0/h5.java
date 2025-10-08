package ls0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class h5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i5 f299662d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5(i5 i5Var, Continuation continuation) {
        super(2, continuation);
        this.f299662d = i5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h5(this.f299662d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h5 h5Var = (h5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        h5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        i5 i5Var = this.f299662d;
        i5Var.f299686a.b();
        i5Var.f299686a.i();
        i5Var.f299688c = true;
        return oh5.f0.f319900a;
    }
}
