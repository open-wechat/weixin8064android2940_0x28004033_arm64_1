package i45;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;

/* loaded from: classes.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f266888d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(n nVar, Continuation continuation) {
        super(2, continuation);
        this.f266888d = nVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f266888d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e eVar = (e) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        eVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        n nVar = this.f266888d;
        LifecycleScope lifecycleScopeB3 = nVar.B3();
        if (lifecycleScopeB3 != null) {
            kotlinx.coroutines.o0 o0Var = p1.f293214a;
            kotlinx.coroutines.l.d(lifecycleScopeB3, kotlinx.coroutines.internal.b0.f293133a, null, new d(nVar, null), 2, null);
        }
        return oh5.f0.f319900a;
    }
}
