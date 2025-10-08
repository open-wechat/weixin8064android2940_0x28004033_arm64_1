package s62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;

/* loaded from: classes3.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n82.b f352230d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j82.a f352231e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f352232f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(n82.b bVar, j82.a aVar, y yVar, Continuation continuation) {
        super(2, continuation);
        this.f352230d = bVar;
        this.f352231e = aVar;
        this.f352232f = yVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f352230d, this.f352231e, this.f352232f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t tVar = (t) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        tVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.l.c(this.f352230d, p1.f293216c, kotlinx.coroutines.z0.UNDISPATCHED, new s(this.f352231e, this.f352232f, null));
        return oh5.f0.f319900a;
    }
}
