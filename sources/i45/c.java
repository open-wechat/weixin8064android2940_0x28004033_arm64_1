package i45;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;

/* loaded from: classes.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f266876d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x25.l0 f266877e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(n nVar, x25.l0 l0Var, Continuation continuation) {
        super(2, continuation);
        this.f266876d = nVar;
        this.f266877e = l0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f266876d, this.f266877e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c cVar = (c) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        cVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        b bVar = new b();
        n nVar = this.f266876d;
        LifecycleScope lifecycleScopeB3 = nVar.B3();
        if (lifecycleScopeB3 != null) {
            kotlinx.coroutines.o0 o0Var = p1.f293214a;
            kotlinx.coroutines.l.d(lifecycleScopeB3, kotlinx.coroutines.internal.b0.f293133a, null, new a(nVar, bVar, null), 2, null);
        }
        n.I3(nVar, this.f266877e);
        return oh5.f0.f319900a;
    }
}
