package i45;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;

/* loaded from: classes.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f266955d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x25.m f266956e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(i0 i0Var, x25.m mVar, Continuation continuation) {
        super(2, continuation);
        this.f266955d = i0Var;
        this.f266956e = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x(this.f266955d, this.f266956e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        x xVar = (x) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        xVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        if (zu4.e.f447591a.a()) {
            i0 i0Var = this.f266955d;
            LifecycleScope lifecycleScopeB3 = i0Var.B3();
            x25.m mVar = this.f266956e;
            if (lifecycleScopeB3 != null) {
                kotlinx.coroutines.o0 o0Var = p1.f293214a;
                kotlinx.coroutines.l.d(lifecycleScopeB3, kotlinx.coroutines.internal.b0.f293133a, null, new v(i0Var, mVar, null), 2, null);
            }
            LifecycleScope lifecycleScopeB32 = i0Var.B3();
            if (lifecycleScopeB32 != null) {
                kotlinx.coroutines.o0 o0Var2 = p1.f293214a;
                kotlinx.coroutines.l.d(lifecycleScopeB32, kotlinx.coroutines.internal.b0.f293133a, null, new w(i0Var, mVar, null), 2, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
