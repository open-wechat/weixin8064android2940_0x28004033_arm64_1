package sz2;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f359865d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x25.m f359866e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(o0 o0Var, x25.m mVar, Continuation continuation) {
        super(2, continuation);
        this.f359865d = o0Var;
        this.f359866e = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0(this.f359865d, this.f359866e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g0 g0Var = (g0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        g0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        o0 o0Var;
        LifecycleScope lifecycleScopeB3;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        if (zu4.e.f447591a.a() && (lifecycleScopeB3 = (o0Var = this.f359865d).B3()) != null) {
            kotlinx.coroutines.o0 o0Var2 = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(lifecycleScopeB3, kotlinx.coroutines.internal.b0.f293133a, null, new f0(o0Var, this.f359866e, null), 2, null);
        }
        return oh5.f0.f319900a;
    }
}
