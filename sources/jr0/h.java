package jr0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282607d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282608e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f282608e = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f282608e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282607d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.q2 q2Var = this.f282608e.f283119w;
            if (q2Var != null) {
                z7 this_run = this.f282608e;
                kotlin.jvm.internal.o.f(this_run, "$this_run");
                this.f282607d = 1;
                if (z7.a(this_run, q2Var, "AIGCJobFinished", this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
