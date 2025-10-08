package rb2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class m1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f344014d;

    public m1(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m1(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new m1((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f344014d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            vi0.d0 d0Var = vi0.d0.f381965a;
            vi0.l lVar = vi0.l.f382053f;
            this.f344014d = 1;
            if (d0Var.a(lVar, this) == aVar) {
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
