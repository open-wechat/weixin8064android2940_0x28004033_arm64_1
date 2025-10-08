package tz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.q84;
import wq4.s84;

/* loaded from: classes4.dex */
public final class b0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e0 f368317d;

    public b0(e0 e0Var) {
        this.f368317d = e0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nz3.p pVarA;
        q84 q84VarW0;
        e0 e0Var = this.f368317d;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper$reportExportAsync$1");
        try {
            pVarA = e0.a(e0Var);
        } catch (Throwable th6) {
            m2.n("MicroMsg.FlexibleShareHelper", th6, "[-] Exception was thrown when report.", new Object[0]);
        }
        if (pVarA != null && (q84VarW0 = pVarA.W0()) != null) {
            com.tencent.mm.app.u0 u0Var = new com.tencent.mm.app.u0(3, com.tencent.mm.app.t0.VIDEO, null);
            nz3.p pVarA2 = e0.a(e0Var);
            u0Var.f51194b = pVarA2 != null ? pVarA2.getUserName() : null;
            nz3.p pVarA3 = e0.a(e0Var);
            u0Var.f51196d = pVarA3 != null ? pVarA3.G0() : 0L;
            u0Var.f51198f = q84VarW0.f408102g;
            s84 s84Var = q84VarW0.f408109p;
            u0Var.f51199g = (int) s84Var.f409681d;
            u0Var.f51200h = (int) s84Var.f409682e;
            u0Var.f51201i = q84VarW0.f408104i;
            u0Var.f51202j = (int) q84VarW0.R;
            u0Var.f51205m = q84VarW0.M;
            com.tencent.mm.app.v0.a(u0Var);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper$reportExportAsync$1");
            return;
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper$reportExportAsync$1");
    }
}
