package s72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class u2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f353369d;

    /* renamed from: e */
    public final /* synthetic */ n3 f353370e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(n3 n3Var, Continuation continuation) {
        super(2, continuation);
        this.f353370e = n3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u2(this.f353370e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.flow.i2 i2Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f353369d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            n3 n3Var = this.f353370e;
            l2 l2Var = (l2) n3Var.A3(l2.class);
            if (l2Var == null || (i2Var = l2Var.f353095f) == null) {
                return oh5.f0.f319900a;
            }
            t2 t2Var = new t2(n3Var);
            this.f353369d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(t2Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}
