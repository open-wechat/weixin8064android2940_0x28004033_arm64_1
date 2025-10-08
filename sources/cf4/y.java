package cf4;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.b05;
import wq4.fy4;

/* loaded from: classes10.dex */
public final class y implements df4.b {

    /* renamed from: a */
    public final /* synthetic */ e0 f23481a;

    /* renamed from: b */
    public final /* synthetic */ b05 f23482b;

    public y(e0 e0Var, b05 b05Var) {
        this.f23481a = e0Var;
        this.f23482b = b05Var;
    }

    @Override // df4.b
    public void a(fy4 fy4Var) {
        e0 e0Var = this.f23481a;
        if (fy4Var != null && fy4Var.f399496e == 3) {
            e0Var.c(this.f23482b);
        } else {
            m2.j("WeCoinSubscribeLogic", "click intercept", null);
            e0Var.f23416a.f237871c.invoke(new ge4.n(ge4.p.f237874d));
        }
    }
}
