package nd4;

import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import nh.w0;
import yg.r1;
import yg.w1;

/* loaded from: classes11.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f310410d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i iVar) {
        super(0);
        this.f310410d = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        wg.u uVar;
        if (!pg.d.c() || (uVar = (wg.u) pg.d.d().a(wg.u.class)) == null) {
            return null;
        }
        w0 w0Var = new w0(uVar.f391888h, "voIpProf");
        w0Var.F(JiffiesMonitorFeature$JiffiesSnapshot.class);
        int i16 = xk5.a.f424571f;
        xk5.d dVar = xk5.d.f424575g;
        w0Var.H(w1.class, xk5.a.b(xk5.c.d(30, dVar)));
        w0Var.H(r1.class, xk5.a.b(xk5.c.d(this.f310410d.f310425h, dVar)));
        return w0Var;
    }
}
