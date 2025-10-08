package g10;

import bv4.n0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.p2;
import kotlinx.coroutines.x0;

/* loaded from: classes7.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f234961d;

    /* renamed from: e */
    public final /* synthetic */ k30.g f234962e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(k30.g gVar, Continuation continuation) {
        super(2, continuation);
        this.f234962e = gVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f234962e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f234961d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            o30.r rVar = (o30.r) ((qr.x0) n0.c(qr.x0.class));
            k30.g gVar = this.f234962e;
            kotlinx.coroutines.flow.j jVarTa = rVar.Ta(gVar);
            n nVar = new n(gVar);
            this.f234961d = 1;
            if (p2.k((p2) jVarTa, nVar, this) == aVar) {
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
