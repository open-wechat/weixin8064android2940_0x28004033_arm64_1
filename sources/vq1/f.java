package vq1;

import com.tencent.mm.modelbase.s1;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;
import rg0.j1;

/* loaded from: classes12.dex */
public final class f implements Runnable {

    /* renamed from: d */
    public static final f f385453d = new f();

    @Override // java.lang.Runnable
    public final void run() {
        s1 s1Var;
        try {
            if (j1.h()) {
                rg0.y yVarN = j1.n();
                int iO = (yVarN == null || (s1Var = yVarN.f345592b) == null) ? -100 : s1Var.o();
                if (iO != 4 && iO != 6) {
                    m2.j("MicroMsg.CgiReportService", "checkNetWorkStatus cur network status lost", null);
                    xq1.g gVar = xq1.g.f426907a;
                    xq1.g.f426908b.set(false);
                } else {
                    ((t0) t0.f344539d).A("MicroMsg.CgiReportService");
                    m2.j("MicroMsg.CgiReportService", "checkNetWorkStatus cur network status active", null);
                    xq1.g gVar2 = xq1.g.f426907a;
                    xq1.g.f426908b.set(true);
                }
            }
        } catch (Exception unused) {
        }
    }
}
