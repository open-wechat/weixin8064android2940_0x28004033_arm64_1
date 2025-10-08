package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class kc extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f431102d;

    /* renamed from: e */
    public final /* synthetic */ tc f431103e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc(tc tcVar, Continuation continuation) {
        super(2, continuation);
        this.f431103e = tcVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new kc(this.f431103e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((kc) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431102d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            tc tcVar = this.f431103e;
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.b2) tcVar.business(zd2.b2.class)).f443591m;
            jc jcVar = new jc(tcVar);
            this.f431102d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(jcVar, this) == aVar) {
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
