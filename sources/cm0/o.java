package cm0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes13.dex */
public final class o extends vh5.l implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ p f25092d;

    /* renamed from: e */
    public final /* synthetic */ byte[] f25093e;

    /* renamed from: f */
    public final /* synthetic */ int f25094f;

    /* renamed from: g */
    public final /* synthetic */ int f25095g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar, byte[] bArr, int i16, int i17, Continuation continuation) {
        super(1, continuation);
        this.f25092d = pVar;
        this.f25093e = bArr;
        this.f25094f = i16;
        this.f25095g = i17;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new o(this.f25092d, this.f25093e, this.f25094f, this.f25095g, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o oVar = (o) create((Continuation) obj);
        f0 f0Var = f0.f319900a;
        oVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        rm0.f fVar = this.f25092d.f25099g;
        if (fVar != null) {
            fVar.q(this.f25093e);
        }
        rm0.f fVar2 = this.f25092d.f25099g;
        if (fVar2 != null) {
            fVar2.w(this.f25094f, this.f25095g);
        }
        p pVar = this.f25092d;
        rm0.f fVar3 = pVar.f25099g;
        if (fVar3 != null) {
            fVar3.u(pVar.f25097e.f4316c.f4312a, this.f25092d.f25097e.f4316c.f4313b);
        }
        p pVar2 = this.f25092d;
        rm0.f fVar4 = pVar2.f25099g;
        if (fVar4 != null) {
            fVar4.f346944n = pVar2.f25097e.f4317d;
        }
        p pVar3 = this.f25092d;
        rm0.f fVar5 = pVar3.f25099g;
        if (fVar5 != null) {
            fVar5.f346946p = pVar3.f25097e.f4318e;
        }
        rm0.f fVar6 = this.f25092d.f25099g;
        if (fVar6 != null) {
            fVar6.o();
        }
        return f0.f319900a;
    }
}
