package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class o0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f431382d;

    /* renamed from: e */
    public final /* synthetic */ t0 f431383e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(t0 t0Var, Continuation continuation) {
        super(2, continuation);
        this.f431383e = t0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o0(this.f431383e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((o0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431382d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            t0 t0Var = this.f431383e;
            com.tencent.mm.sdk.platformtools.m2.j(t0Var.f431742m, "onViewMount audienceAction collect!", null);
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.t4) t0Var.business(zd2.t4.class)).f444102z;
            n0 n0Var = new n0(t0Var);
            this.f431382d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(n0Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}
