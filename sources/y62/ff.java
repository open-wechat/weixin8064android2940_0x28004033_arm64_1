package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ff extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f430639d;

    /* renamed from: e */
    public final /* synthetic */ jf f430640e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ff(jf jfVar, Continuation continuation) {
        super(2, continuation);
        this.f430640e = jfVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ff(this.f430640e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((ff) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f430639d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            jf jfVar = this.f430640e;
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.z0) jfVar.business(zd2.z0.class)).f444365i;
            ef efVar = new ef(jfVar);
            this.f430639d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(efVar, this) == aVar) {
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
