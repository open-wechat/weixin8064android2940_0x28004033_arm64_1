package s72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class g2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f352970d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l2 f352971e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(l2 l2Var, Continuation continuation) {
        super(2, continuation);
        this.f352971e = l2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g2(this.f352971e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f352970d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l2 l2Var = this.f352971e;
            kotlinx.coroutines.flow.i2 i2Var = l2Var.f353095f;
            if (i2Var == null) {
                return oh5.f0.f319900a;
            }
            f2 f2Var = new f2(l2Var);
            this.f352970d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(f2Var, this) == aVar) {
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
