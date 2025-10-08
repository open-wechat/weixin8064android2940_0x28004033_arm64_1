package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ic extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f430902d;

    /* renamed from: e */
    public final /* synthetic */ tc f430903e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ic(tc tcVar, Continuation continuation) {
        super(2, continuation);
        this.f430903e = tcVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ic(this.f430903e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ic) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f430902d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            tc tcVar = this.f430903e;
            zd2.b2 b2Var = (zd2.b2) tcVar.business(zd2.b2.class);
            hc hcVar = new hc(tcVar);
            this.f430902d = 1;
            if (b2Var.O3(hcVar, true, this) == aVar) {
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
