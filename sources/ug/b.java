package ug;

import android.os.Build;
import nh.d1;
import nh.l;
import vg.f;
import wi.h;
import xg.f0;
import yg.c1;
import yg.c2;
import yg.l3;
import yg.r1;
import yg.t1;
import yg.w1;

/* loaded from: classes11.dex */
public final class b extends d1 {

    /* renamed from: b */
    public final /* synthetic */ c f372742b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, f0 f0Var) {
        super(f0Var, "finderFeed");
        this.f372742b = cVar;
    }

    @Override // nh.d1
    public void a() {
        f(this.f372742b.f372744a);
        b(true, false);
        c();
        e();
        g(10000L);
        c1 c1Var = this.f311236a;
        c1Var.H(w1.class, 10000L);
        c1Var.H(l3.class, 10000L);
        c1Var.F(vg.b.class);
        c1Var.H(r1.class, 10000L);
        c1Var.H(vg.c.class, 10000L);
        c1Var.H(t1.class, 10000L);
        c1Var.H(f.class, 5000L);
        if (Build.VERSION.SDK_INT >= 29) {
            c1Var.H(c2.class, 10000L);
        }
        if (h.f392171a) {
            c1Var.H(l.class, 10000L);
        }
    }
}
