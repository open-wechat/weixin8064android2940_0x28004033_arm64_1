package rc2;

import md2.k4;
import qb2.nc;
import wq4.qx1;

/* loaded from: classes3.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ d2 f344342d;

    /* renamed from: e */
    public final /* synthetic */ qx1 f344343e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(d2 d2Var, qx1 qx1Var) {
        super(0);
        this.f344342d = d2Var;
        this.f344343e = qx1Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("liveId=");
        sb6.append(this.f344342d.N3());
        sb6.append(", promoteId=");
        qx1 qx1Var = this.f344343e;
        sb6.append(qx1Var != null ? Long.valueOf(qx1Var.getLong(4)) : null);
        sb6.append(",isAnchor=");
        sb6.append(k4.f304092a.A1());
        sb6.append(", isAssistant=");
        zd2.v0 v0Var = (zd2.v0) nc.f334681a.i(zd2.v0.class);
        sb6.append(v0Var != null ? Boolean.valueOf(v0Var.Q) : null);
        return sb6.toString();
    }
}
