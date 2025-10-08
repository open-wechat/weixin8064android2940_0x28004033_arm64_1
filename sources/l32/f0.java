package l32;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes2.dex */
public final class f0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f295546d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(i0 i0Var, Continuation continuation) {
        super(2, continuation);
        this.f295546d = i0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f0(this.f295546d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f0 f0Var = (f0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        f0Var.invokeSuspend(f0Var2);
        return f0Var2;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        l0 l0Var = this.f295546d.f295556c;
        if (l0Var != null) {
            l0Var.d().f(false);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }
}
