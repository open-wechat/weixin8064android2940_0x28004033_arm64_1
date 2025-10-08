package te2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.fs1;

/* loaded from: classes.dex */
public final class z extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f364136d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f364137e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(m82.h hVar, Continuation continuation, kotlin.jvm.internal.h0 h0Var) {
        super(2, continuation);
        this.f364136d = hVar;
        this.f364137e = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z(this.f364136d, continuation, this.f364137e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z zVar = (z) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        zVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        fs1 fs1Var = (fs1) ((m82.i) this.f364136d).f303345b;
        StringBuilder sb6 = new StringBuilder("[FinderLiveMakeLotteryOrderRequest] sucess, pb = ");
        kotlin.jvm.internal.o.d(fs1Var);
        sb6.append(ah0.b0.g(fs1Var));
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLotteryGiftCreate", sb6.toString(), null);
        this.f364137e.f292782d = fs1Var;
        return oh5.f0.f319900a;
    }
}
