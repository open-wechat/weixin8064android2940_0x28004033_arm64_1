package xs0;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import ls0.g5;

/* loaded from: classes6.dex */
public final class i2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f427382d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l2 f427383e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ls0.b0 f427384f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(l2 l2Var, ls0.b0 b0Var, Continuation continuation) {
        super(2, continuation);
        this.f427383e = l2Var;
        this.f427384f = b0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i2(this.f427383e, this.f427384f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f427382d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        try {
        } catch (Throwable th6) {
            Result.Companion companion = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Result.Companion companion2 = Result.INSTANCE;
            g5 g5Var = g5.f299614a;
            g5.x(g5Var, false, false, 3, null);
            this.f427382d = 1;
            if (g5Var.g(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Result.m311constructorimpl(f0Var);
        l2 l2Var = this.f427383e;
        l2Var.T3().dismiss();
        this.f427382d = 2;
        return l2.v4(l2Var, this.f427384f, this) == aVar ? aVar : f0Var;
    }
}
