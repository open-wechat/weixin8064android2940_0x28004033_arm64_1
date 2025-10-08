package com.tencent.mm.plugin.appbrand.report.quality;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class p implements Runnable {

    /* renamed from: d */
    public long f83175d = 0;

    /* renamed from: e */
    public final /* synthetic */ r f83176e;

    public p(r rVar, m mVar) {
        this.f83176e = rVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        r rVar = this.f83176e;
        if (rVar.f83213h == null) {
            return;
        }
        if (rVar.f83214i) {
            r rVar2 = this.f83176e;
            synchronized (rVar2) {
                if (rVar2.f83213h != null) {
                    m2.j("MicroMsg.AppBrandRuntimeEventReporter", rVar2.f83213h.f83043e + " newReport", null);
                    new y().a(rVar2.f83213h, rVar2.f83210e);
                    m2.j("MicroMsg.AppBrandRuntimeEventReporter", rVar2.f83213h.f83043e + " newReport finish", null);
                }
            }
        }
        r rVar3 = this.f83176e;
        synchronized (rVar3) {
            if (rVar3.f83210e != null) {
                ((HashMap) rVar3.f83210e).clear();
            }
        }
        if (this.f83176e.f83215j) {
            ((rd5.t0) rd5.t0.f344539d).j(this.f83176e.f83208c, this.f83175d);
        }
    }
}
