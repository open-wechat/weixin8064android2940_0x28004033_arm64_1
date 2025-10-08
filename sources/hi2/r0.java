package hi2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class r0 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f261877d;

    public r0(Continuation continuation) {
        super(3, continuation);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        r0 r0Var = new r0((Continuation) obj3);
        r0Var.f261877d = (kotlinx.coroutines.flow.k) obj;
        oh5.f0 f0Var = oh5.f0.f319900a;
        r0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.j("Finder.NewLoader", "observeState catch: " + ((kotlinx.coroutines.flow.k) this.f261877d), null);
        return oh5.f0.f319900a;
    }
}
