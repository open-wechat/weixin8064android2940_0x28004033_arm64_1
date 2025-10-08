package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class on extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f431427d;

    /* renamed from: e */
    public final /* synthetic */ qn f431428e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public on(qn qnVar, Continuation continuation) {
        super(2, continuation);
        this.f431428e = qnVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new on(this.f431428e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((on) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431427d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            qn qnVar = this.f431428e;
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.z0) qnVar.getStore().business(zd2.z0.class)).f444365i;
            nn nnVar = new nn(qnVar);
            this.f431427d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(nnVar, this) == aVar) {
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
