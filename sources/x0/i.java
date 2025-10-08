package x0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f418772d;

    /* renamed from: e */
    public final /* synthetic */ k f418773e;

    /* renamed from: f */
    public final /* synthetic */ w0.k2 f418774f;

    /* renamed from: g */
    public final /* synthetic */ di5.p f418775g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, w0.k2 k2Var, di5.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f418773e = kVar;
        this.f418774f = k2Var;
        this.f418775g = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f418773e, this.f418774f, this.f418775g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f418772d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k kVar = this.f418773e;
            w0.n2 n2Var = kVar.f418810c;
            u0 u0Var = kVar.f418809b;
            this.f418772d = 1;
            w0.k2 k2Var = this.f418774f;
            di5.p pVar = this.f418775g;
            n2Var.getClass();
            if (kotlinx.coroutines.y0.f(new w0.m2(k2Var, n2Var, pVar, u0Var, null), this) == aVar) {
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
