package pb2;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.x0;
import oh5.f0;
import zd2.r4;

/* loaded from: classes3.dex */
public final class i extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f326362d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f326363e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(o oVar, Continuation continuation) {
        super(2, continuation);
        this.f326363e = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f326363e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f326362d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            o oVar = this.f326363e;
            i2 i2Var = ((r4) oVar.business(r4.class)).f444056n;
            h hVar = new h(oVar);
            this.f326362d = 1;
            if (((g3) i2Var).a(hVar, this) == aVar) {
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
