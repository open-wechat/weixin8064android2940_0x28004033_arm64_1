package l52;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class b1 extends vh5.l implements di5.p {
    public b1(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b1(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        b1 b1Var = new b1((Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        b1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.j("FinderLongVideoShareContract", "delete see later fail", null);
        return oh5.f0.f319900a;
    }
}
