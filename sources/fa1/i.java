package fa1;

import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.multitask.s0;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes6.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j f227601d;

    public i(j jVar, f fVar) {
        this.f227601d = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f227601d.f227603b == null) {
            return;
        }
        k6 k6Var = this.f227601d.f227603b;
        if (k6Var.q0() || k6Var.R) {
            m2.s("MicroMsg.AppBrandMultiTaskLogic", "initFloatBallHelper in work thread, but runtime finished", null);
            return;
        }
        if (k6Var.U() == null) {
            m2.s("MicroMsg.AppBrandMultiTaskLogic", "init, context is null", null);
            return;
        }
        if (this.f227601d.f227604c != null) {
            this.f227601d.f227604c.getClass();
        }
        c cVar = new c(new e(k6Var), k6Var);
        this.f227601d.f227604c = cVar;
        cVar.y(1, s0.b(k6Var.f70470m, k6Var.f70472o.f72851g));
        if (k6Var.a0().f72879r2 != null) {
            cVar.b0(k6Var.a0().f72879r2.f70639d);
        } else {
            m2.e("MicroMsg.AppBrandMultiTaskLogic", "multiTaskData null! enter scene:%d", Integer.valueOf(k6Var.D1()));
            if (k6Var.D1() == 1089 || k6Var.D1() == 1104) {
                cVar.f13441n = true;
            } else {
                cVar.f13441n = false;
            }
        }
        if (this.f227601d.f227603b != null) {
            k6Var.e1(new h(this));
            return;
        }
        ((t0) t0.f344539d).B(new g(this));
    }
}
