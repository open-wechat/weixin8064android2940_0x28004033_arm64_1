package j35;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f276557d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x25.m f276558e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(t tVar, x25.m mVar, Continuation continuation) {
        super(2, continuation);
        this.f276557d = tVar;
        this.f276558e = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f276557d, this.f276558e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        m mVar = (m) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        mVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        t tVar = this.f276557d;
        LifecycleScope lifecycleScopeB3 = tVar.B3();
        if (lifecycleScopeB3 != null) {
            o0 o0Var = p1.f293214a;
            kotlinx.coroutines.l.d(lifecycleScopeB3, kotlinx.coroutines.internal.b0.f293133a, null, new l(tVar, this.f276558e, null), 2, null);
        }
        return oh5.f0.f319900a;
    }
}
