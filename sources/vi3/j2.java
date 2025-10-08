package vi3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class j2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n2 f382591d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(n2 n2Var, Continuation continuation) {
        super(2, continuation);
        this.f382591d = n2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j2(this.f382591d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j2 j2Var = (j2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        j2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        n2 n2Var = this.f382591d;
        n2Var.b().animate().alpha(0.0f).withEndAction(new i2(n2Var)).start();
        return oh5.f0.f319900a;
    }
}
