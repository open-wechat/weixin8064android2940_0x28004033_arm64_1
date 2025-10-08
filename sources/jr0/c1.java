package jr0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class c1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f282481d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f282481d = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c1(this.f282481d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        di5.a aVar2 = this.f282481d.f283099i;
        if (aVar2 == null) {
            return null;
        }
        aVar2.invoke();
        return oh5.f0.f319900a;
    }
}
