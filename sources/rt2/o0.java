package rt2;

import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class o0 implements z10.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p0 f349509a;

    public o0(p0 p0Var) {
        this.f349509a = p0Var;
    }

    @Override // z10.a
    public void a() {
        p0 p0Var = this.f349509a;
        if (p0Var.f349512g.f55461h < 0 || ((ArrayList) p0Var.f349513h).size() < p0Var.f349512g.f55461h) {
            p0Var.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((ArrayList) p0Var.f349513h).add(Long.valueOf(jCurrentTimeMillis));
        }
    }
}
