package r82;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.e3;
import kotlinx.coroutines.flow.g3;

/* loaded from: classes3.dex */
public final class z0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f343346d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2 f343347e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(o2 o2Var, Continuation continuation) {
        super(2, continuation);
        this.f343347e = o2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z0(this.f343347e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((z0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f343346d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            o2 o2Var = this.f343347e;
            e3 e3Var = o2Var.e4().A;
            y0 y0Var = new y0(o2Var);
            this.f343346d = 1;
            if (((g3) e3Var).a(y0Var, this) == aVar) {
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
