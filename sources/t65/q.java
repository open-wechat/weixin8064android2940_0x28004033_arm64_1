package t65;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.p1;

/* loaded from: classes.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f361889d;

    /* renamed from: e */
    public final /* synthetic */ t f361890e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(t tVar, Continuation continuation) {
        super(2, continuation);
        this.f361890e = tVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f361890e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f361889d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f361889d = 1;
            if (j1.b(6000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        kotlinx.coroutines.o0 o0Var = p1.f293214a;
        f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        p pVar = new p(this.f361890e, null);
        this.f361889d = 2;
        if (kotlinx.coroutines.l.g(f3Var, pVar, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
