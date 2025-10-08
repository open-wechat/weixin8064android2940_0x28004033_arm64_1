package n80;

import android.content.Context;
import bv4.n0;
import bv4.w;
import co4.q;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import iw1.c0;
import rd5.t0;
import ti1.q0;

@cv4.b
/* loaded from: classes6.dex */
public class o extends w implements m {

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f309383d = false;

    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        if (a3.s()) {
            c0 c0Var = c0.clicfg_expt_test_1;
            String str = z.f182616a;
            if (pg.a.i("clicfg_report_ipc_to_mm", vs4.c.a() || ((q0) ((q) n0.c(q.class))).ya())) {
                this.f309383d = true;
                ((t0) t0.f344539d).g(new o$$a());
            }
        }
        ql3.f fVar = ql3.f.INSTANCE;
        g0 g0Var = g0.INSTANCE;
        fVar.getClass();
        m2.j("MicroMsg.ReportService", "instance set %s", g0Var);
        fVar.f338031d = g0Var;
    }
}
