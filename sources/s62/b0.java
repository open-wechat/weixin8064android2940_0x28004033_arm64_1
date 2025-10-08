package s62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;

/* loaded from: classes3.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n82.b f352178d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vk5.l f352179e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e0 f352180f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(n82.b bVar, vk5.l lVar, e0 e0Var, Continuation continuation) {
        super(2, continuation);
        this.f352178d = bVar;
        this.f352179e = lVar;
        this.f352180f = e0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b0(this.f352178d, this.f352179e, this.f352180f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        b0 b0Var = (b0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        b0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.l.c(this.f352178d, p1.f293216c, kotlinx.coroutines.z0.UNDISPATCHED, new a0(this.f352179e, this.f352180f, null));
        return oh5.f0.f319900a;
    }
}
