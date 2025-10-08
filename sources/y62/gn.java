package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class gn extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f430744d;

    /* renamed from: e */
    public final /* synthetic */ qn f430745e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.h0 f430746f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gn(qn qnVar, kotlin.jvm.internal.h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f430745e = qnVar;
        this.f430746f = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new gn(this.f430745e, this.f430746f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((gn) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f430744d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            qn qnVar = this.f430745e;
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.l1) qnVar.business(zd2.l1.class)).f443908m;
            fn fnVar = new fn(qnVar, this.f430746f);
            this.f430744d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(fnVar, this) == aVar) {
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
