package hi2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class e0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f261791d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f261792e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(a1 a1Var, Continuation continuation) {
        super(2, continuation);
        this.f261792e = a1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e0(this.f261792e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f261791d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            a1 a1Var = this.f261792e;
            kotlinx.coroutines.flow.m0 m0Var = new kotlinx.coroutines.flow.m0(((p1) ((oh5.n) a1Var.f261765q).getValue()).f261872c, new c0(null));
            d0 d0Var = new d0(a1Var);
            this.f261791d = 1;
            if (m0Var.a(d0Var, this) == aVar) {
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
