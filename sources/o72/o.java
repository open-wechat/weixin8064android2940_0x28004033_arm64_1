package o72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import oh5.f0;

/* loaded from: classes.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f317093d;

    public o(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new o((Continuation) obj2).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f317093d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f317093d = 1;
            if (j1.b(350L, this) == aVar) {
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
