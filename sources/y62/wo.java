package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class wo extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f432092d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zo f432093e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wo(zo zoVar, Continuation continuation) {
        super(2, continuation);
        this.f432093e = zoVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new wo(this.f432093e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((wo) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f432092d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            zo zoVar = this.f432093e;
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.c6) zoVar.business(zd2.c6.class)).f443666v;
            vo voVar = new vo(zoVar);
            this.f432092d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(voVar, this) == aVar) {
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
