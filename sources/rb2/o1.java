package rb2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class o1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f344021d;

    public o1(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o1(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new o1((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f344021d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            vi0.i1 i1Var = vi0.i1.f382029a;
            vi0.v0 v0Var = vi0.v0.f382098f;
            this.f344021d = 1;
            if (i1Var.a(v0Var, this) == aVar) {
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
