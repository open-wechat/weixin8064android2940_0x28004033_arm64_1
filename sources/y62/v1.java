package y62;

import wq4.cz3;

/* loaded from: classes.dex */
public final class v1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f431952d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ cz3 f431953e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(y1 y1Var, cz3 cz3Var) {
        super(0);
        this.f431952d = y1Var;
        this.f431953e = cz3Var;
    }

    @Override // di5.a
    public Object invoke() {
        y1 y1Var = this.f431952d;
        ((zd2.v0) y1Var.business(zd2.v0.class)).M5 = this.f431953e;
        cz3 cz3Var = ((zd2.v0) y1Var.business(zd2.v0.class)).M5;
        if (cz3Var != null) {
            y1.N3(y1Var, cz3Var);
        }
        return oh5.f0.f319900a;
    }
}
