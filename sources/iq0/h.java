package iq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f271951d;

    /* renamed from: e, reason: collision with root package name */
    public int f271952e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r f271953f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ dq0.d f271954g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(r rVar, dq0.d dVar, Continuation continuation) {
        super(2, continuation);
        this.f271953f = rVar;
        this.f271954g = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f271953f, this.f271954g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        qo0.d dVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f271952e;
        dq0.d dVar2 = this.f271954g;
        r rVar = this.f271953f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            qo0.d dVar3 = qo0.d.f338335n;
            rVar.r(r.c(rVar, dVar3, dVar2));
            if (dVar2.f215429b == lo0.i.f298885d) {
                rVar.r(r.b(rVar, dVar3, dVar2));
                String str = dVar2.f215428a.f29674b;
                kotlin.jvm.internal.o.f(str, "getMaterialID(...)");
                this.f271951d = dVar3;
                this.f271952e = 1;
                if (rVar.h(str, this) == aVar) {
                    return aVar;
                }
                dVar = dVar3;
            }
            return f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        dVar = (qo0.d) this.f271951d;
        ResultKt.throwOnFailure(obj);
        rVar.r(r.a(rVar, dVar, dVar2));
        return f0.f319900a;
    }
}
