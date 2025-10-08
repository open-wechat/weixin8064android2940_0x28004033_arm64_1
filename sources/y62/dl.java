package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class dl extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f430469d;

    /* renamed from: e */
    public final /* synthetic */ fl f430470e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dl(fl flVar, Continuation continuation) {
        super(2, continuation);
        this.f430470e = flVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new dl(this.f430470e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((dl) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f430469d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            fl flVar = this.f430470e;
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.r4) flVar.business(zd2.r4.class)).f444052g;
            cl clVar = new cl(flVar);
            this.f430469d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(clVar, this) == aVar) {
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
