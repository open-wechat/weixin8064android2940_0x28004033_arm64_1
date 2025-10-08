package np0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f313212d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pq0.q f313213e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(pq0.q qVar, Continuation continuation) {
        super(2, continuation);
        this.f313213e = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f313213e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f313212d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f313212d = 1;
            if (this.f313213e.D(this) == aVar) {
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
