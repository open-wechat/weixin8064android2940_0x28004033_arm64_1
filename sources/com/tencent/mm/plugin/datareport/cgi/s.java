package com.tencent.mm.plugin.datareport.cgi;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import rd5.t0;

/* loaded from: classes12.dex */
public class s implements u0 {

    /* renamed from: d */
    public final /* synthetic */ r f91325d;

    public s(r rVar) {
        this.f91325d = rVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(final int i16, final int i17, String str, final n1 n1Var) {
        final r rVar = this.f91325d;
        rVar.getClass();
        ((t0) t0.f344539d).h(new Runnable() { // from class: com.tencent.mm.plugin.datareport.cgi.r$$b
            @Override // java.lang.Runnable
            public final void run() {
                r rVar2 = rVar;
                n1 n1Var2 = n1Var;
                int i18 = i16;
                int i19 = i17;
                if (!rVar2.f91316f.contains(n1Var2)) {
                    m2.s("MicroMsg.SDKCGIReport.ReportDataLogic", "it can not find scene, something warn here.", null);
                } else if (i18 == 0 && i19 == 0) {
                    if (rVar2.f91316f.contains(n1Var2)) {
                        rVar2.f91316f.remove(n1Var2);
                    }
                    if (n1Var2 != null && (n1Var2 instanceof p)) {
                        g gVar = rVar2.f91311a;
                        q qVar = ((p) n1Var2).f91294f;
                        gVar.getClass();
                        if (qVar != null && !x8.K0(qVar.f91300b)) {
                            ((t0) t0.f344539d).h(new f(gVar, qVar), "WAIT_TO_REQ_Thread");
                        }
                    }
                } else {
                    rVar2.a(n1Var2);
                }
                ((t0) t0.f344539d).h(new r$$a(rVar2), "Report_Data_Thread_Send");
            }
        }, "Report_Data_Thread_Send");
    }
}
