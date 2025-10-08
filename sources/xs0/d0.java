package xs0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f427331d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b2 f427332e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(j1.u2 u2Var, b2 b2Var, Continuation continuation) {
        super(2, continuation);
        this.f427331d = u2Var;
        this.f427332e = b2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d0(this.f427331d, this.f427332e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d0 d0Var = (d0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        d0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean zBooleanValue = ((Boolean) this.f427331d.getValue()).booleanValue();
        b2 b2Var = this.f427332e;
        if (zBooleanValue) {
            b2.D3(b2Var);
        } else {
            b2Var.m4();
        }
        return oh5.f0.f319900a;
    }
}
