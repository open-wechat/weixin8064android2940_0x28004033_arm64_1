package xs0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class g1 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f427374d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f427375e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(di5.a aVar, Continuation continuation) {
        super(3, continuation);
        this.f427375e = aVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        g1 g1Var = new g1(this.f427375e, (Continuation) obj3);
        g1Var.f427374d = (Throwable) obj2;
        oh5.f0 f0Var = oh5.f0.f319900a;
        g1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Template.TemplateControlUIC", (Throwable) this.f427374d, "maas error", new Object[0]);
        this.f427375e.invoke();
        return oh5.f0.f319900a;
    }
}
