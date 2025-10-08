package com.tencent.mm.plugin.appbrand.report.quality;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class q implements Runnable {

    /* renamed from: d */
    public long f83178d = 0;

    /* renamed from: e */
    public n f83179e = null;

    /* renamed from: f */
    public boolean f83180f = false;

    /* renamed from: g */
    public final /* synthetic */ r f83181g;

    public q(r rVar, m mVar) {
        this.f83181g = rVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        r1 r1VarB;
        if (this.f83181g.f83213h == null) {
            return;
        }
        if (this.f83179e == null) {
            m2.e("MicroMsg.AppBrandRuntimeEventReporter", "hy: null type! could not happen", null);
        }
        r rVar = this.f83181g;
        n nVar = this.f83179e;
        boolean z16 = this.f83180f;
        synchronized (rVar) {
            QualitySessionRuntime qualitySessionRuntime = rVar.f83213h;
            if (qualitySessionRuntime != null && (r1VarB = r.b(qualitySessionRuntime, nVar)) != null) {
                QualitySessionRuntime qualitySessionRuntime2 = rVar.f83213h;
                boolean z17 = true;
                if (!qualitySessionRuntime2.A) {
                    c.f83077a.j(qualitySessionRuntime2.f83043e, r1VarB);
                    g31.j jVar = new g31.j(rVar.f83213h, r1VarB);
                    if (nVar != n.Full) {
                        z17 = false;
                    }
                    jVar.a(z17);
                } else if (z16) {
                    c.f83077a.j(qualitySessionRuntime2.f83043e, r1VarB);
                } else {
                    g31.j jVar2 = new g31.j(qualitySessionRuntime2, r1VarB);
                    if (nVar != n.Full) {
                        z17 = false;
                    }
                    jVar2.a(z17);
                }
            }
        }
        r rVar2 = this.f83181g;
        rVar2.f83206a.postDelayed(rVar2.f83207b, this.f83178d);
    }
}
