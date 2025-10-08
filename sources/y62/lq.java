package y62;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class lq extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qb2.h f431205d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ er f431206e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lq(qb2.h hVar, er erVar, Continuation continuation) {
        super(2, continuation);
        this.f431205d = hVar;
        this.f431206e = erVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new lq(this.f431205d, this.f431206e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws InterruptedException {
        lq lqVar = (lq) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        lqVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws InterruptedException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ArrayList arrayListD = ph5.c0.d(this.f431205d);
        er erVar = this.f431206e;
        er.P3(erVar, arrayListD);
        er.T3(erVar, arrayListD);
        return oh5.f0.f319900a;
    }
}
