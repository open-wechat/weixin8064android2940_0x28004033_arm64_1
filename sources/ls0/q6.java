package ls0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class q6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f299942d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l7 f299943e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q6(l7 l7Var, Continuation continuation) {
        super(2, continuation);
        this.f299943e = l7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q6(this.f299943e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f299942d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            p6 p6Var = new p6(this.f299943e);
            this.f299942d = 1;
            if (pc.d("223", p6Var, this) == aVar) {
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
