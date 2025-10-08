package vi3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class m2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f382623d;

    /* renamed from: e */
    public final /* synthetic */ n2 f382624e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(n2 n2Var, Continuation continuation) {
        super(2, continuation);
        this.f382624e = n2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m2(this.f382624e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f382623d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f382623d = 1;
            if (kotlinx.coroutines.j1.b(2000L, this) == aVar) {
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
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        l2 l2Var = new l2(this.f382624e, null);
        this.f382623d = 2;
        if (kotlinx.coroutines.l.g(f3Var, l2Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
