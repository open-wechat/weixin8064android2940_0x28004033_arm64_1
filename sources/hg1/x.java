package hg1;

import java.util.function.Consumer;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes8.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Consumer f261449d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f261450e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Consumer consumer, j jVar, Continuation continuation) {
        super(2, continuation);
        this.f261449d = consumer;
        this.f261450e = jVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x(this.f261449d, this.f261450e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        x xVar = (x) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        xVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f261449d.accept(this.f261450e);
        return oh5.f0.f319900a;
    }
}
