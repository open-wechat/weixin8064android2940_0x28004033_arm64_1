package rq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class k3 extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public int f348081d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c5 f348082e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(c5 c5Var, Continuation continuation) {
        super(1, continuation);
        this.f348082e = c5Var;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new k3(this.f348082e, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((k3) create((Continuation) obj)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348081d;
        c5 c5Var = this.f348082e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8VarG3 = c5Var.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            this.f348081d = 1;
            if (y8.T3(y8VarG3, null, null, false, this, 7, null) == aVar) {
                return aVar;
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
        y8 y8VarG32 = c5Var.G3();
        kotlin.jvm.internal.o.f(y8VarG32, "<get-playbackControlUIC>(...)");
        this.f348081d = 2;
        if (y8.T3(y8VarG32, null, null, false, this, 7, null) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
