package cm0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes13.dex */
public final class k extends vh5.l implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ p f25080d;

    /* renamed from: e */
    public final /* synthetic */ lm0.c f25081e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(p pVar, lm0.c cVar, Continuation continuation) {
        super(1, continuation);
        this.f25080d = pVar;
        this.f25081e = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new k(this.f25080d, this.f25081e, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        k kVar = (k) create((Continuation) obj);
        f0 f0Var = f0.f319900a;
        kVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        rm0.a aVar2 = this.f25080d.f25100h;
        if (aVar2 != null) {
            lm0.c cVar = this.f25081e;
            aVar2.w(cVar.f298751m, cVar.f298752n);
        }
        p pVar = this.f25080d;
        rm0.a aVar3 = pVar.f25100h;
        if (aVar3 != null) {
            aVar3.u(pVar.f25097e.f4316c.f4312a, this.f25080d.f25097e.f4316c.f4313b);
        }
        p pVar2 = this.f25080d;
        rm0.a aVar4 = pVar2.f25100h;
        if (aVar4 != null) {
            ((rm0.c) aVar4).H = this.f25081e.f298746e;
        }
        if (aVar4 != null) {
            aVar4.f346944n = pVar2.f25097e.f4317d;
        }
        p pVar3 = this.f25080d;
        rm0.a aVar5 = pVar3.f25100h;
        if (aVar5 != null) {
            aVar5.f346946p = pVar3.f25097e.f4318e;
        }
        rm0.a aVar6 = this.f25080d.f25100h;
        if (aVar6 != null) {
            aVar6.o();
        }
        return f0.f319900a;
    }
}
