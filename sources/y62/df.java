package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class df extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f430458d;

    /* renamed from: e */
    public final /* synthetic */ jf f430459e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public df(jf jfVar, Continuation continuation) {
        super(2, continuation);
        this.f430459e = jfVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new df(this.f430459e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((df) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f430458d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            jf jfVar = this.f430459e;
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.z0) jfVar.business(zd2.z0.class)).f444362f;
            cf cfVar = new cf(jfVar);
            this.f430458d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(cfVar, this) == aVar) {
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
