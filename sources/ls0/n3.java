package ls0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class n3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f299856d;

    public n3(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n3(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new n3((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f299856d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            zj0.p0 p0Var = g5.f299632s;
            if (p0Var != null) {
                this.f299856d = 1;
                if (p0Var.n0(this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        g5 g5Var = g5.f299614a;
        g5.f299632s = null;
        return oh5.f0.f319900a;
    }
}
