package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class qj extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f431542d;

    /* renamed from: e */
    public final /* synthetic */ wj f431543e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj(wj wjVar, Continuation continuation) {
        super(2, continuation);
        this.f431543e = wjVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new qj(this.f431543e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((qj) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431542d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            wj wjVar = this.f431543e;
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.t4) wjVar.business(zd2.t4.class)).f444102z;
            pj pjVar = new pj(wjVar);
            this.f431542d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(pjVar, this) == aVar) {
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
