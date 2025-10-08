package ls0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class d3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f299519d;

    public d3(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d3(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new d3((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f299519d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            g5 g5Var = g5.f299614a;
            this.f299519d = 1;
            if (g5Var.e(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (g5.f299617d != x2.f300153f) {
            return null;
        }
        g5 g5Var2 = g5.f299614a;
        return (f2) kotlinx.coroutines.l.f(null, new s3(null), 1, null);
    }
}
