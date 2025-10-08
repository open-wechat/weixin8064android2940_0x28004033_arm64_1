package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ld extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f431179d;

    /* renamed from: e */
    public final /* synthetic */ xd f431180e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld(xd xdVar, Continuation continuation) {
        super(2, continuation);
        this.f431180e = xdVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ld(this.f431180e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((ld) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431179d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            xd xdVar = this.f431180e;
            kotlinx.coroutines.flow.h2 h2Var = ((zd2.b2) xdVar.business(zd2.b2.class)).f443590i;
            kd kdVar = new kd(xdVar);
            this.f431179d = 1;
            kotlinx.coroutines.flow.p2 p2Var = (kotlinx.coroutines.flow.p2) h2Var;
            p2Var.getClass();
            if (kotlinx.coroutines.flow.p2.k(p2Var, kdVar, this) == aVar) {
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
