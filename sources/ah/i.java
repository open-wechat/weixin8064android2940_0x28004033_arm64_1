package ah;

import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$UidJiffiesSnapshot;
import yg.c1;
import yg.f1;
import yg.j1;
import yg.l3;
import yg.n3;
import yg.r1;
import yg.w1;

/* loaded from: classes11.dex */
public class i implements f4.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f3227a;

    public i(k kVar) {
        this.f3227a = kVar;
    }

    @Override // f4.i
    public Object get() {
        c1 c1Var = new c1(this.f3227a.f3231c.f3244f, "topIndicator");
        c1Var.F(JiffiesMonitorFeature$UidJiffiesSnapshot.class);
        c1Var.F(f1.class);
        c1Var.F(j1.class);
        c1Var.F(bh.g.class);
        c1Var.F(n3.class);
        c1Var.H(w1.class, 500L);
        c1Var.H(r1.class, 500L);
        c1Var.H(l3.class, 500L);
        return c1Var;
    }
}
