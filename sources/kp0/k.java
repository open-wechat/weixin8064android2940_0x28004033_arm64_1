package kp0;

import cp0.i1;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import rq0.y8;

/* loaded from: classes6.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f293414d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f293415e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(i1 i1Var, Continuation continuation) {
        super(2, continuation);
        this.f293415e = i1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f293415e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f293414d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8VarG3 = this.f293415e.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            this.f293414d = 1;
            if (y8.T3(y8VarG3, null, null, false, this, 7, null) == aVar) {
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
