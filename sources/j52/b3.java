package j52;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class b3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f276919d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qp2.f f276920e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(m82.h hVar, Continuation continuation, qp2.f fVar) {
        super(2, continuation);
        this.f276919d = hVar;
        this.f276920e = fVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b3(this.f276919d, continuation, this.f276920e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        b3 b3Var = (b3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        b3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f276919d).f303333b;
        this.f276920e.b();
        com.tencent.mm.sdk.platformtools.m2.e("FinderLivePersonalCente", "get live info failed " + aVar2.f303331a, null);
        return oh5.f0.f319900a;
    }
}
