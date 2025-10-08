package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class gs extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f430763d;

    public gs(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new gs(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new gs((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f430763d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            vi0.d0 d0Var = vi0.d0.f381965a;
            vi0.l lVar = vi0.l.f382052e;
            this.f430763d = 1;
            obj = d0Var.a(lVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            vi0.d0.f381965a.c();
        }
        return oh5.f0.f319900a;
    }
}
