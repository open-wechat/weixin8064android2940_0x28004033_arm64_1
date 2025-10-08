package cp0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class s5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f205030d;

    /* renamed from: e */
    public final /* synthetic */ q6 f205031e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s5(q6 q6Var, Continuation continuation) {
        super(2, continuation);
        this.f205031e = q6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s5(this.f205031e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f205030d;
        q6 q6Var = this.f205031e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.q2 q2Var = q6Var.H;
            if (q2Var != null) {
                this.f205030d = 1;
                if (((kotlinx.coroutines.b3) q2Var).S(this) == aVar) {
                    return aVar;
                }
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
        t6 t6Var = t6.f205049e;
        this.f205030d = 2;
        if (q6.g4(q6Var, t6Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
