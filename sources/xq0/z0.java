package xq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class z0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f426859d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f426860e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(di5.l lVar, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f426859d = lVar;
        this.f426860e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z0(this.f426859d, this.f426860e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z0 z0Var = (z0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        z0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f426859d.invoke(Boolean.valueOf(this.f426860e));
        return oh5.f0.f319900a;
    }
}
