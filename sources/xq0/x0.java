package xq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class x0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f426813d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(e1 e1Var, Continuation continuation) {
        super(2, continuation);
        this.f426813d = e1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x0(this.f426813d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        x0 x0Var = (x0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        x0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        if (this.f426813d.f426319d) {
            kotlinx.coroutines.l.f(null, new w0(this.f426813d, null), 1, null);
            this.f426813d.f426319d = false;
        }
        return oh5.f0.f319900a;
    }
}
