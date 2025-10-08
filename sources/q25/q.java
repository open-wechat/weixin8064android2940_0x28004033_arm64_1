package q25;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f332782d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h2 f332783e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qb3.d f332784f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(h2 h2Var, qb3.d dVar, Continuation continuation) {
        super(2, continuation);
        this.f332783e = h2Var;
        this.f332784f = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f332783e, this.f332784f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f332782d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f332782d = 1;
            if (this.f332783e.emit(this.f332784f, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
