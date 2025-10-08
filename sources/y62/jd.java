package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class jd extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f431008d;

    /* renamed from: e */
    public final /* synthetic */ xd f431009e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jd(xd xdVar, Continuation continuation) {
        super(2, continuation);
        this.f431009e = xdVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new jd(this.f431009e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((jd) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431008d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            xd xdVar = this.f431009e;
            kotlinx.coroutines.flow.h2 h2Var = ((zd2.b2) xdVar.business(zd2.b2.class)).f443594p;
            id idVar = new id(xdVar);
            this.f431008d = 1;
            kotlinx.coroutines.flow.p2 p2Var = (kotlinx.coroutines.flow.p2) h2Var;
            p2Var.getClass();
            if (kotlinx.coroutines.flow.p2.k(p2Var, idVar, this) == aVar) {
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
