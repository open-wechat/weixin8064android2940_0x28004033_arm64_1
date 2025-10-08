package rq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class k5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n5 f348085d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.vfs.r6 f348086e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5(n5 n5Var, com.tencent.mm.vfs.r6 r6Var, Continuation continuation) {
        super(2, continuation);
        this.f348085d = n5Var;
        this.f348086e = r6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k5(this.f348085d, this.f348086e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k5 k5Var = (k5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        k5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        n5 n5Var = this.f348085d;
        n5.O3(n5Var, n5Var.f348178x, this.f348086e);
        return oh5.f0.f319900a;
    }
}
