package jr0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class t2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282915d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f282916e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z7 f282917f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f282917f = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        t2 t2Var = new t2(this.f282917f, continuation);
        t2Var.f282916e = obj;
        return t2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282915d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f282916e;
            this.f282915d = 1;
            if (z7.k(this.f282917f, x0Var, this) == aVar) {
                return aVar;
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
