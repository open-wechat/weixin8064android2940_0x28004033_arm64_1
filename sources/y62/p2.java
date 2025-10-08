package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class p2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q2 f431453d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f431454e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f431455f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f431456g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(q2 q2Var, int i16, boolean z16, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f431453d = q2Var;
        this.f431454e = i16;
        this.f431455f = z16;
        this.f431456g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p2(this.f431453d, this.f431454e, this.f431455f, this.f431456g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p2 p2Var = (p2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        p2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        o2 o2Var = new o2(this.f431456g);
        q2 q2Var = this.f431453d;
        int i16 = ((zd2.v0) q2Var.business(zd2.v0.class)).f444195p;
        StringBuilder sb6 = new StringBuilder("commonAnchorFlagClick anchorStatusFlag: ");
        int i17 = this.f431454e;
        sb6.append(i17);
        sb6.append(" lastAnchorStateFlag:");
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicSettingModeController", sb6.toString(), null);
        ((zd2.v0) q2Var.business(zd2.v0.class)).n5(i17);
        ((zd2.c5) q2Var.business(zd2.c5.class)).A3();
        if (this.f431455f) {
            m2 m2Var = new m2(q2Var, i17, o2Var, i16);
            qb2.dd ddVarC3 = q2Var.C3();
            if (ddVarC3 != null) {
                qb2.dd.b(ddVarC3, ((zd2.x0) q2Var.business(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) q2Var.business(zd2.x0.class)).f444313m, ((zd2.v0) q2Var.business(zd2.v0.class)).f444195p, 0, false, m2Var, 24, null);
            }
        } else {
            o2Var.invoke(Boolean.TRUE, null);
        }
        return oh5.f0.f319900a;
    }
}
