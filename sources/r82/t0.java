package r82;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.e3;
import kotlinx.coroutines.flow.g3;

/* loaded from: classes3.dex */
public final class t0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f343311d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2 f343312e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(o2 o2Var, Continuation continuation) {
        super(2, continuation);
        this.f343312e = o2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t0(this.f343312e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((t0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f343311d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            o2 o2Var = this.f343312e;
            e3 e3Var = o2Var.e4().f2619t;
            s0 s0Var = new s0(o2Var);
            this.f343311d = 1;
            if (((g3) e3Var).a(s0Var, this) == aVar) {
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
