package ka2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.x0;
import oh5.f0;
import zd2.z0;

/* loaded from: classes3.dex */
public final class h extends vh5.l implements di5.p {
    public int L;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f287952d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(w wVar, Continuation continuation) {
        super(2, continuation);
        this.f287952d = wVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f287952d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.L;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            w wVar = this.f287952d;
            i2 i2Var = ((z0) wVar.P0(z0.class)).f444369p;
            p.d dVar = new p.d(wVar);
            this.L = 1;
            if (((g3) i2Var).a(dVar, this) == aVar) {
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
