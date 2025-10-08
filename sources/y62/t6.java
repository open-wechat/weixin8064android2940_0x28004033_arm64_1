package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class t6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f431762d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j7 f431763e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t6(j7 j7Var, Continuation continuation) {
        super(2, continuation);
        this.f431763e = j7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t6(this.f431763e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431762d;
        j7 j7Var = this.f431763e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long j16 = j7Var.f430986v;
            this.f431762d = 1;
            if (kotlinx.coroutines.j1.b(j16, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        j7Var.a4(y5.f432236m);
        return oh5.f0.f319900a;
    }
}
