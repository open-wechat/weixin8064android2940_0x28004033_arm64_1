package j52;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.n72;

/* loaded from: classes.dex */
public final class q0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f277178d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v1 f277179e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f277180f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(m82.h hVar, Continuation continuation, v1 v1Var, kotlin.jvm.internal.h0 h0Var) {
        super(2, continuation);
        this.f277178d = hVar;
        this.f277179e = v1Var;
        this.f277180f = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q0(this.f277178d, continuation, this.f277179e, this.f277180f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        q0 q0Var = (q0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        q0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        n72 n72Var = (n72) ((m82.i) this.f277178d).f303345b;
        String str = this.f277179e.f277249d;
        StringBuilder sb6 = new StringBuilder("[FinderMakePackageOrderRequest] sucess, pb = ");
        kotlin.jvm.internal.o.d(n72Var);
        sb6.append(ah0.b0.g(n72Var));
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        this.f277180f.f292782d = n72Var;
        return oh5.f0.f319900a;
    }
}
