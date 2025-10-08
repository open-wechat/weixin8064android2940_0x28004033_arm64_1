package u75;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class w1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f371245d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bd0.p1 f371246e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t2 f371247f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(bd0.p1 p1Var, t2 t2Var, Continuation continuation) {
        super(2, continuation);
        this.f371246e = p1Var;
        this.f371247f = t2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w1(this.f371246e, this.f371247f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f371245d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            bd0.p1 p1Var = this.f371246e;
            if (p1Var != null) {
                this.f371245d = 1;
                if (p1Var.h(this.f371247f, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
