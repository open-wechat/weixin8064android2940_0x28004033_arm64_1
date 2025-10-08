package bh2;

import di5.p;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes9.dex */
public final class h extends vh5.l implements p {
    public h(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h hVar = new h((Continuation) obj2);
        f0 f0Var = f0.f319900a;
        hVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        k kVar = k.f15920a;
        HashMap map = k.f15922c;
        String str = k.f15927h;
        map.put(str, str);
        k.f15934o = false;
        return f0.f319900a;
    }
}
