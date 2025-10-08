package com.tencent.mm.plugin.report.service;

import com.tencent.mm.autogen.events.PostSyncTaskEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes4.dex */
public class i0 extends sg0.x {

    /* renamed from: d */
    public final /* synthetic */ j0 f148949d;

    public i0(j0 j0Var) {
        this.f148949d = j0Var;
    }

    @Override // sg0.t
    public void b() {
        final g0 g0Var = this.f148949d.f148952d;
        g0 g0Var2 = g0.INSTANCE;
        g0Var.getClass();
        final k0 k0Var = new k0(g0Var);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        new IListener<PostSyncTaskEvent>(b0Var) { // from class: com.tencent.mm.plugin.report.service.ReportManager$3
            {
                this.__eventId = -790196534;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                Object objM;
                if (g0Var.f148851p <= 0 && (objM = j1.u().d().m(y2.USERINFO_CLOG_SAMPLING_REFRESH_TIME_LONG, null)) != null && (objM instanceof Long)) {
                    g0Var.f148851p = ((Long) objM).longValue();
                }
                if (!g0Var.f148852q && System.currentTimeMillis() - g0Var.f148851p <= 86400000) {
                    return true;
                }
                j1.e().k(k0Var, 100L);
                return true;
            }
        }.alive();
        j1.d().a(701, new l0(g0Var, k0Var));
    }
}
