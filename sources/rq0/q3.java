package rq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class q3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f348277d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c5 f348278e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(c5 c5Var, Continuation continuation) {
        super(2, continuation);
        this.f348278e = c5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q3(this.f348278e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348277d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8VarG3 = this.f348278e.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            this.f348277d = 1;
            if (y8.k4(y8VarG3, false, this, 1, null) == aVar) {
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
