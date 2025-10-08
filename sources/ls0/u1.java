package ls0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes15.dex */
public final class u1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f300040d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f2 f300041e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(f2 f2Var, Continuation continuation) {
        super(2, continuation);
        this.f300041e = f2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u1(this.f300041e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f300040d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            f2 f2Var = this.f300041e;
            t1 t1Var = new t1(f2Var);
            this.f300040d = 1;
            if (f2Var.c("1008", t1Var, this) == aVar) {
                return aVar;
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
