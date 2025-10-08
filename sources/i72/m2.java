package i72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qb2.yc;

/* loaded from: classes3.dex */
public final class m2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y2 f267846d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yc f267847e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(y2 y2Var, yc ycVar, Continuation continuation) {
        super(2, continuation);
        this.f267846d = y2Var;
        this.f267847e = ycVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m2(this.f267846d, this.f267847e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        m2 m2Var = (m2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        m2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        yc ycVar = this.f267847e;
        this.f267846d.S3(ycVar.f335168a, ycVar.f335172e, "createVisitorBattle");
        return oh5.f0.f319900a;
    }
}
