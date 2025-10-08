package rg2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f345642d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(z1 z1Var, Continuation continuation) {
        super(2, continuation);
        this.f345642d = z1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a0(this.f345642d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a0 a0Var = (a0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        a0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f345642d.y(false);
        return oh5.f0.f319900a;
    }
}
