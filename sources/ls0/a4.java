package ls0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class a4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f299427d;

    public a4(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a4(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new a4((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f299427d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            g5 g5Var = g5.f299614a;
            this.f299427d = 1;
            obj = g5.c(g5Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
