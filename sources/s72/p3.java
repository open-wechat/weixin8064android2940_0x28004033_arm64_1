package s72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class p3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f353215d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v3 f353216e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3(v3 v3Var, Continuation continuation) {
        super(2, continuation);
        this.f353216e = v3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p3(this.f353216e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f353215d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            v3 v3Var = this.f353216e;
            kotlinx.coroutines.flow.i2 i2Var = v3Var.f353422i;
            if (i2Var == null) {
                return oh5.f0.f319900a;
            }
            o3 o3Var = new o3(v3Var);
            this.f353215d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(o3Var, this) == aVar) {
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
