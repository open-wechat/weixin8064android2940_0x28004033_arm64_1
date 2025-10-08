package i45;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;

/* loaded from: classes.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f266935d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x25.m f266936e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(t tVar, x25.m mVar, Continuation continuation) {
        super(2, continuation);
        this.f266935d = tVar;
        this.f266936e = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f266935d, this.f266936e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        r rVar = (r) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        rVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean zA = zu4.e.f447591a.a();
        ArrayList arrayListR1 = kz2.r.aa().r1();
        boolean z16 = !(arrayListR1 == null || arrayListR1.isEmpty());
        LifecycleScope lifecycleScopeB3 = this.f266935d.B3();
        if (lifecycleScopeB3 != null) {
            kotlinx.coroutines.o0 o0Var = p1.f293214a;
            kotlinx.coroutines.l.d(lifecycleScopeB3, kotlinx.coroutines.internal.b0.f293133a, null, new q(zA, this.f266935d, this.f266936e, z16, null), 2, null);
        }
        return oh5.f0.f319900a;
    }
}
