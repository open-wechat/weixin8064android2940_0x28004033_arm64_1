package sg1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class e1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gf5.x f355823d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(gf5.x xVar, Continuation continuation) {
        super(2, continuation);
        this.f355823d = xVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e1(this.f355823d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e1 e1Var = (e1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        e1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        i0 i0Var = i0.f355834a;
        gf5.x progressModel = this.f355823d;
        kotlin.jvm.internal.o.g(progressModel, "progressModel");
        i0.f355839f = progressModel;
        i0Var.h();
        return oh5.f0.f319900a;
    }
}
