package xq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class v0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f426765d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(e1 e1Var, Continuation continuation) {
        super(2, continuation);
        this.f426765d = e1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v0(this.f426765d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v0 v0Var = (v0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        v0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        if (!this.f426765d.f426319d) {
            kotlinx.coroutines.l.f(null, new u0(this.f426765d, null), 1, null);
            this.f426765d.f426319d = true;
        }
        return oh5.f0.f319900a;
    }
}
