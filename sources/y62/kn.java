package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class kn extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f431125d;

    /* renamed from: e */
    public final /* synthetic */ qn f431126e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kn(qn qnVar, Continuation continuation) {
        super(2, continuation);
        this.f431126e = qnVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new kn(this.f431126e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((kn) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431125d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            qn qnVar = this.f431126e;
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.l1) qnVar.getStore().business(zd2.l1.class)).f443906h;
            jn jnVar = new jn(qnVar);
            this.f431125d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(jnVar, this) == aVar) {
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
