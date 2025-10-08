package e45;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;

/* loaded from: classes.dex */
public final class w0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x25.l0 f218557d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b1 f218558e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x25.m f218559f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(x25.l0 l0Var, b1 b1Var, x25.m mVar, Continuation continuation) {
        super(2, continuation);
        this.f218557d = l0Var;
        this.f218558e = b1Var;
        this.f218559f = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w0(this.f218557d, this.f218558e, this.f218559f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        w0 w0Var = (w0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        w0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        b1 b1Var;
        LifecycleScope lifecycleScopeB3;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        if (zu4.e.f447591a.a()) {
            x25.l0 l0Var = this.f218557d;
            if (!((l0Var.F & 4) > 0) && (lifecycleScopeB3 = (b1Var = this.f218558e).B3()) != null) {
                kotlinx.coroutines.o0 o0Var = p1.f293214a;
                kotlinx.coroutines.l.d(lifecycleScopeB3, kotlinx.coroutines.internal.b0.f293133a, null, new v0(b1Var, this.f218559f, l0Var, null), 2, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
