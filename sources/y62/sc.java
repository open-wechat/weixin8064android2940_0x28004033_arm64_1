package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class sc extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f431687d;

    /* renamed from: e */
    public final /* synthetic */ tc f431688e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sc(tc tcVar, Continuation continuation) {
        super(2, continuation);
        this.f431688e = tcVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new sc(this.f431688e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((sc) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431687d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            tc tcVar = this.f431688e;
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.b2) tcVar.business(zd2.b2.class)).f443595q;
            rc rcVar = new rc(tcVar);
            this.f431687d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(rcVar, this) == aVar) {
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
