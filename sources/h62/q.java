package h62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import qb2.w6;
import wq4.jo1;

/* loaded from: classes3.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f259291d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jo1 f259292e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(jo1 jo1Var, Continuation continuation) {
        super(2, continuation);
        this.f259292e = jo1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f259292e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f259291d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            w6 w6Var = w6.f335063a;
            jo1 it = this.f259292e;
            kotlin.jvm.internal.o.f(it, "$it");
            this.f259291d = 1;
            if (w6Var.k(it, this) == aVar) {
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
