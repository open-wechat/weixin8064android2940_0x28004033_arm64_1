package x0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f418901d;

    /* renamed from: e */
    public final /* synthetic */ r f418902e;

    /* renamed from: f */
    public final /* synthetic */ w0.k2 f418903f;

    /* renamed from: g */
    public final /* synthetic */ di5.p f418904g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(r rVar, w0.k2 k2Var, di5.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f418902e = rVar;
        this.f418903f = k2Var;
        this.f418904g = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f418902e, this.f418903f, this.f418904g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f418901d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            r rVar = this.f418902e;
            w0.n2 n2Var = rVar.f418923c;
            p2 p2Var = rVar.f418922b;
            o oVar = new o(rVar, this.f418904g, null);
            this.f418901d = 1;
            w0.k2 k2Var = this.f418903f;
            n2Var.getClass();
            if (kotlinx.coroutines.y0.f(new w0.m2(k2Var, n2Var, oVar, p2Var, null), this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
