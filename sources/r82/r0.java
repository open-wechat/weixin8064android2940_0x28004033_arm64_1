package r82;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class r0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f343298d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2 f343299e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(o2 o2Var, Continuation continuation) {
        super(2, continuation);
        this.f343299e = o2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        r0 r0Var = new r0(this.f343299e, continuation);
        r0Var.f343298d = obj;
        return r0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        r0 r0Var = (r0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        r0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f343298d;
        o2 o2Var = this.f343299e;
        o2Var.M = kotlinx.coroutines.l.d(x0Var, null, null, new q0(o2Var, null), 3, null);
        return oh5.f0.f319900a;
    }
}
