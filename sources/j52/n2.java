package j52;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class n2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f277124d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qp2.f f277125e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(m82.h hVar, Continuation continuation, qp2.f fVar) {
        super(2, continuation);
        this.f277124d = hVar;
        this.f277125e = fVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n2(this.f277124d, continuation, this.f277125e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        n2 n2Var = (n2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        n2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f277124d).f303333b;
        this.f277125e.b();
        com.tencent.mm.sdk.platformtools.m2.e("FinderLivePersonalCente", "get live info failed " + aVar2.f303331a, null);
        return oh5.f0.f319900a;
    }
}
