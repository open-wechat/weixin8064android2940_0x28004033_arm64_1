package x0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class u3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f418983d;

    /* renamed from: e */
    public /* synthetic */ Object f418984e;

    /* renamed from: f */
    public final /* synthetic */ h2 f418985f;

    /* renamed from: g */
    public final /* synthetic */ di5.q f418986g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f418987h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(h2 h2Var, di5.q qVar, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f418985f = h2Var;
        this.f418986g = qVar;
        this.f418987h = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        u3 u3Var = new u3(this.f418985f, this.f418986g, this.f418987h, continuation);
        u3Var.f418984e = obj;
        return u3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u3) create((l2.a0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f418983d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            t3 t3Var = new t3(this.f418985f, (l2.a0) this.f418984e, this.f418986g, this.f418987h, null);
            this.f418983d = 1;
            if (kotlinx.coroutines.y0.f(t3Var, this) == aVar) {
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
