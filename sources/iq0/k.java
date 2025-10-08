package iq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f271963d;

    /* renamed from: e, reason: collision with root package name */
    public int f271964e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dq0.d f271965f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r f271966g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f271967h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(dq0.d dVar, r rVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f271965f = dVar;
        this.f271966g = rVar;
        this.f271967h = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f271965f, this.f271966g, this.f271967h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        qo0.d dVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f271964e;
        r rVar = this.f271966g;
        dq0.d dVar2 = this.f271965f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.maas.material.g gVar = dVar2.f215428a.f29673a;
            kotlin.jvm.internal.o.f(gVar, "getMaterialScene(...)");
            qo0.d dVarC = qo0.e.c(gVar);
            rVar.r(r.c(rVar, dVarC, dVar2));
            dq0.d dVar3 = this.f271965f;
            lo0.i iVar = dVar3.f215429b;
            if (iVar != lo0.i.f298885d) {
                if (iVar == lo0.i.f298887f) {
                    r.m(this.f271966g, dVar3, this.f271967h, false, 4, null);
                }
                return f0.f319900a;
            }
            rVar.r(r.b(rVar, dVarC, dVar3));
            String str = dVar2.f215428a.f29674b;
            kotlin.jvm.internal.o.f(str, "getMaterialID(...)");
            this.f271963d = dVarC;
            this.f271964e = 1;
            Object objH = rVar.h(str, this);
            if (objH == aVar) {
                return aVar;
            }
            dVar = dVarC;
            obj = objH;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dVar = (qo0.d) this.f271963d;
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            rVar.r(r.a(rVar, dVar, dVar2));
            r.m(this.f271966g, this.f271965f, this.f271967h, false, 4, null);
        }
        return f0.f319900a;
    }
}
