package u75;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class l3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f371041d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(Runnable runnable, Continuation continuation) {
        super(2, continuation);
        this.f371041d = runnable;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l3(this.f371041d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        l3 l3Var = (l3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        l3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f371041d.run();
        return oh5.f0.f319900a;
    }
}
