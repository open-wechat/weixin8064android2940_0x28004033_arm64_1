package p62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.rv1;

/* loaded from: classes3.dex */
public final class c6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f324674d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l8 f324675e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ rv1 f324676f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Integer f324677g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(l8 l8Var, rv1 rv1Var, Integer num, Continuation continuation) {
        super(2, continuation);
        this.f324675e = l8Var;
        this.f324676f = rv1Var;
        this.f324677g = num;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        c6 c6Var = new c6(this.f324675e, this.f324676f, this.f324677g, continuation);
        c6Var.f324674d = obj;
        return c6Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c6 c6Var = (c6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        c6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f324674d;
        Integer num = this.f324677g;
        l8 l8Var = this.f324675e;
        l8Var.k4(true, new a6(kotlinx.coroutines.l.d(x0Var, null, null, new b6(l8Var, this.f324676f, num, null), 3, null)));
        return oh5.f0.f319900a;
    }
}
