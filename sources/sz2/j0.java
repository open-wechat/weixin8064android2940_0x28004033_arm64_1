package sz2;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class j0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f359890d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x25.m f359891e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(o0 o0Var, x25.m mVar, Continuation continuation) {
        super(2, continuation);
        this.f359890d = o0Var;
        this.f359891e = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j0(this.f359890d, this.f359891e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j0 j0Var = (j0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        j0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        o0 o0Var = this.f359890d;
        LifecycleScope lifecycleScopeB3 = o0Var.B3();
        if (lifecycleScopeB3 != null) {
            kotlinx.coroutines.o0 o0Var2 = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(lifecycleScopeB3, kotlinx.coroutines.internal.b0.f293133a, null, new i0(o0Var, this.f359891e, null), 2, null);
        }
        return oh5.f0.f319900a;
    }
}
