package i45;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;

/* loaded from: classes.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f266883d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x25.m f266884e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x25.l0 f266885f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(i0 i0Var, x25.m mVar, x25.l0 l0Var, Continuation continuation) {
        super(2, continuation);
        this.f266883d = i0Var;
        this.f266884e = mVar;
        this.f266885f = l0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d0(this.f266883d, this.f266884e, this.f266885f, continuation);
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
        i0 i0Var;
        LifecycleScope lifecycleScopeB3;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        if (zu4.e.f447591a.a() && (lifecycleScopeB3 = (i0Var = this.f266883d).B3()) != null) {
            kotlinx.coroutines.o0 o0Var = p1.f293214a;
            kotlinx.coroutines.l.d(lifecycleScopeB3, kotlinx.coroutines.internal.b0.f293133a, null, new c0(i0Var, this.f266884e, this.f266885f, null), 2, null);
        }
        return oh5.f0.f319900a;
    }
}
