package cp0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class j6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f204868d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q6 f204869e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6(q6 q6Var, Continuation continuation) {
        super(2, continuation);
        this.f204869e = q6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j6(this.f204869e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f204868d;
        q6 q6Var = this.f204869e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.q2 q2Var = q6Var.H;
            if (q2Var != null) {
                this.f204868d = 1;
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
        this.f204868d = 2;
        if (q6.g4(q6Var, t6Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
