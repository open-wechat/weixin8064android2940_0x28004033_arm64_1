package m53;

import a10.s0;
import b10.y;
import bv4.n0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes2.dex */
public final class p extends vh5.l implements di5.p {
    public p(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new p((Continuation) obj2).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean zSa = ((s0) ((y) n0.c(y.class))).sa();
        f0 f0Var = f0.f319900a;
        if (zSa) {
            return f0Var;
        }
        ((s0) ((y) n0.c(y.class))).ya();
        return f0Var;
    }
}
