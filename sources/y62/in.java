package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class in extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f430919d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qn f430920e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f430921f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public in(qn qnVar, kotlin.jvm.internal.h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f430920e = qnVar;
        this.f430921f = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new in(this.f430920e, this.f430921f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((in) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f430919d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            qn qnVar = this.f430920e;
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.z0) qnVar.business(zd2.z0.class)).f444365i;
            hn hnVar = new hn(qnVar, this.f430921f);
            this.f430919d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(hnVar, this) == aVar) {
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
