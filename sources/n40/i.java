package n40;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;
import vi0.d0;

/* loaded from: classes.dex */
public final class i extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f308651d;

    public i(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new i((Continuation) obj2).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f308651d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            d0 d0Var = d0.f381965a;
            vi0.l lVar = vi0.l.f382054g;
            this.f308651d = 1;
            if (d0Var.a(lVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
