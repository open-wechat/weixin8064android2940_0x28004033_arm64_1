package cs0;

import di5.q;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;
import vh5.l;

/* loaded from: classes.dex */
public final class d extends l implements q {
    public d(Continuation continuation) {
        super(3, continuation);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        ((Boolean) obj2).booleanValue();
        return new d((Continuation) obj3).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        return Boolean.FALSE;
    }
}
