package s62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;

/* loaded from: classes3.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n82.b f352244d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j82.g f352245e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f352246f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(n82.b bVar, j82.g gVar, y yVar, Continuation continuation) {
        super(2, continuation);
        this.f352244d = bVar;
        this.f352245e = gVar;
        this.f352246f = yVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f352244d, this.f352245e, this.f352246f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        w wVar = (w) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        wVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.l.c(this.f352244d, p1.f293216c, kotlinx.coroutines.z0.UNDISPATCHED, new v(this.f352245e, this.f352246f, null));
        return oh5.f0.f319900a;
    }
}
