package c72;

import wq4.ux3;

/* loaded from: classes13.dex */
public final class i2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l2 f20079d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ od2.u1 f20080e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(l2 l2Var, od2.u1 u1Var) {
        super(2);
        this.f20079d = l2Var;
        this.f20080e = u1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        l2 l2Var = this.f20079d;
        x xVar = l2Var.f20097a;
        xVar.f20183v = false;
        ld2.u.p(xVar, kotlinx.coroutines.p1.f293216c, null, new h2((ux3) obj, this.f20080e, l2Var, null), 2, null);
        return oh5.f0.f319900a;
    }
}
