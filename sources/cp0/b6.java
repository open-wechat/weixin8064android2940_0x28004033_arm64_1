package cp0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class b6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q6 f204742d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ dp0.h f204743e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(q6 q6Var, dp0.h hVar, Continuation continuation) {
        super(2, continuation);
        this.f204742d = q6Var;
        this.f204743e = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b6(this.f204742d, this.f204743e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        b6 b6Var = (b6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        b6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oq0.g gVar;
        oq0.g gVar2;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        q6 q6Var = this.f204742d;
        pq0.a0 a0VarO4 = q6Var.o4();
        dp0.h hVar = this.f204743e;
        if (a0VarO4 != null && (gVar2 = a0VarO4.H) != null) {
            gVar2.f(hVar.f215263a);
        }
        pq0.a0 a0VarO42 = q6Var.o4();
        if (a0VarO42 != null && (gVar = a0VarO42.H) != null) {
            gVar.b(hVar.f215263a);
        }
        return oh5.f0.f319900a;
    }
}
