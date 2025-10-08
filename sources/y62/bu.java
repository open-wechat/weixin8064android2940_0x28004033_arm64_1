package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class bu extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ju f430332d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bu(ju juVar, Continuation continuation) {
        super(2, continuation);
        this.f430332d = juVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new bu(this.f430332d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((bu) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        d62.q qVar = (d62.q) this.f430332d.E3(d62.q.class);
        if (qVar == null) {
            return null;
        }
        qVar.B1();
        return oh5.f0.f319900a;
    }
}
