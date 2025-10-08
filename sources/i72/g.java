package i72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import zd2.d4;

/* loaded from: classes3.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f267740d;

    /* renamed from: e */
    public final /* synthetic */ h f267741e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, Continuation continuation) {
        super(2, continuation);
        this.f267741e = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f267741e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((g) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f267740d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            h hVar = this.f267741e;
            kotlinx.coroutines.flow.i2 i2Var = ((d4) hVar.business(d4.class)).K;
            f fVar = new f(hVar);
            this.f267740d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(fVar, this) == aVar) {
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
