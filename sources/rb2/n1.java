package rb2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class n1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f344016d;

    public n1(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n1(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new n1((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f344016d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            vi0.t0 t0Var = vi0.t0.f382084a;
            vi0.h0 h0Var = vi0.h0.f381999f;
            this.f344016d = 1;
            if (t0Var.a(h0Var, this) == aVar) {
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
