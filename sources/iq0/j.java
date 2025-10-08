package iq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f271959d;

    /* renamed from: e, reason: collision with root package name */
    public int f271960e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dq0.d f271961f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r f271962g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(dq0.d dVar, r rVar, Continuation continuation) {
        super(2, continuation);
        this.f271961f = dVar;
        this.f271962g = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f271961f, this.f271962g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        qo0.d dVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f271960e;
        r rVar = this.f271962g;
        dq0.d dVar2 = this.f271961f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.maas.material.g gVar = dVar2.f215428a.f29673a;
            kotlin.jvm.internal.o.f(gVar, "getMaterialScene(...)");
            qo0.d dVarC = qo0.e.c(gVar);
            rVar.r(r.c(rVar, dVarC, dVar2));
            if (dVar2.f215429b == lo0.i.f298885d) {
                rVar.r(r.b(rVar, dVarC, dVar2));
                String str = dVar2.f215428a.f29674b;
                kotlin.jvm.internal.o.f(str, "getMaterialID(...)");
                this.f271959d = dVarC;
                this.f271960e = 1;
                if (rVar.h(str, this) == aVar) {
                    return aVar;
                }
                dVar = dVarC;
            }
            return f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        dVar = (qo0.d) this.f271959d;
        ResultKt.throwOnFailure(obj);
        rVar.r(r.a(rVar, dVar, dVar2));
        return f0.f319900a;
    }
}
