package sg1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class f1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gf5.y f355826d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(gf5.y yVar, Continuation continuation) {
        super(2, continuation);
        this.f355826d = yVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f1(this.f355826d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f1 f1Var = (f1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        f1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        i0 i0Var = i0.f355834a;
        gf5.y sceneModel = this.f355826d;
        kotlin.jvm.internal.o.g(sceneModel, "sceneModel");
        i0.f355840g = sceneModel;
        i0Var.h();
        return oh5.f0.f319900a;
    }
}
