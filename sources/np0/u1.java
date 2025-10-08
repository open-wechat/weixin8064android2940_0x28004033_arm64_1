package np0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rq0.y8;

/* loaded from: classes6.dex */
public final class u1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f313222d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pq0.q f313223e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j2 f313224f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(pq0.q qVar, j2 j2Var, Continuation continuation) {
        super(2, continuation);
        this.f313223e = qVar;
        this.f313224f = j2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u1(this.f313223e, this.f313224f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f313222d;
        j2 j2Var = this.f313224f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f313222d = 1;
            if (this.f313223e.D(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                j2Var.A4();
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        y8 y8VarG3 = j2Var.G3();
        kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
        this.f313222d = 2;
        if (y8.T3(y8VarG3, null, null, false, this, 7, null) == aVar) {
            return aVar;
        }
        j2Var.A4();
        return oh5.f0.f319900a;
    }
}
