package r82;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.e3;
import kotlinx.coroutines.flow.g3;

/* loaded from: classes3.dex */
public final class c1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f343147d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2 f343148e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(o2 o2Var, Continuation continuation) {
        super(2, continuation);
        this.f343148e = o2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c1(this.f343148e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((c1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f343147d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            o2 o2Var = this.f343148e;
            e3 e3Var = o2Var.e4().f2609g;
            b1 b1Var = new b1(o2Var);
            this.f343147d = 1;
            if (((g3) e3Var).a(b1Var, this) == aVar) {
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
