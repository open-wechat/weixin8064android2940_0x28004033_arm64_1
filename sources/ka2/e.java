package ka2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.p2;
import kotlinx.coroutines.x0;
import oh5.f0;
import zd2.d4;

/* loaded from: classes3.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f287947d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f287948e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(w wVar, Continuation continuation) {
        super(2, continuation);
        this.f287948e = wVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f287948e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f287947d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            w wVar = this.f287948e;
            h2 h2Var = ((d4) wVar.P0(d4.class)).f443691f;
            d dVar = new d(wVar);
            this.f287947d = 1;
            p2 p2Var = (p2) h2Var;
            p2Var.getClass();
            if (p2.k(p2Var, dVar, this) == aVar) {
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
