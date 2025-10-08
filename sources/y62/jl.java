package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class jl extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f431024d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kl f431025e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jl(kl klVar, Continuation continuation) {
        super(2, continuation);
        this.f431025e = klVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new jl(this.f431025e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((jl) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431024d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kl klVar = this.f431025e;
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.d4) klVar.business(zd2.d4.class)).f443692g;
            il ilVar = new il(klVar);
            this.f431024d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(ilVar, this) == aVar) {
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
