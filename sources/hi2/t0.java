package hi2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class t0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f261884d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f261885e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f261886f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(a1 a1Var, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f261885e = a1Var;
        this.f261886f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t0(this.f261885e, this.f261886f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f261884d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.m0 m0Var = new kotlinx.coroutines.flow.m0(((p1) ((oh5.n) this.f261885e.f261765q).getValue()).f261872c, new r0(null));
            s0 s0Var = new s0(this.f261886f);
            this.f261884d = 1;
            if (m0Var.a(s0Var, this) == aVar) {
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
