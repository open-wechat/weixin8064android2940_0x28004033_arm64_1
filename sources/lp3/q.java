package lp3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.e1;
import kotlinx.coroutines.f1;

/* loaded from: classes3.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f299139d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f299140e;

    public q(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        q qVar = new q(continuation);
        qVar.f299140e = obj;
        return qVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f299139d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            e1 e1VarB = kotlinx.coroutines.l.b((kotlinx.coroutines.x0) this.f299140e, null, null, new p(null), 3, null);
            this.f299139d = 1;
            if (((f1) e1VarB).f(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
