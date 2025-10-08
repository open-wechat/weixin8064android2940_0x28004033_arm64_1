package com.tencent.mm.plugin.appbrand.report.quality;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes8.dex */
public class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r f83166d;

    public o(r rVar, m mVar) {
        this.f83166d = rVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        r rVar = this.f83166d;
        if (rVar.f83213h == null) {
            return;
        }
        if (rVar.f83214i) {
            m2.j("MicroMsg.AppBrandRuntimeEventReporter", "NewCollectionTask:" + this.f83166d.f83213h.f83043e, null);
            r rVar2 = this.f83166d;
            synchronized (rVar2) {
                QualitySessionRuntime qualitySessionRuntime = rVar2.f83213h;
                if (qualitySessionRuntime != null) {
                    r1 r1VarB = r.b(qualitySessionRuntime, n.Light);
                    QualitySessionRuntime qualitySessionRuntime2 = rVar2.f83213h;
                    String str = qualitySessionRuntime2.f83043e;
                    rVar2.a(qualitySessionRuntime2, r1VarB);
                    String.valueOf(r1VarB);
                    if (((HashMap) rVar2.f83210e).containsKey(Integer.valueOf(rVar2.f83211f))) {
                        if (((HashMap) rVar2.f83210e).get(Integer.valueOf(rVar2.f83211f)) != null) {
                            String str2 = rVar2.f83213h.f83043e;
                            ((List) ((HashMap) rVar2.f83210e).get(Integer.valueOf(rVar2.f83211f))).add(r1VarB);
                        }
                    } else if (((HashMap) rVar2.f83210e).size() < 6) {
                        String str3 = rVar2.f83213h.f83043e;
                        ((HashMap) rVar2.f83210e).put(Integer.valueOf(rVar2.f83211f), new ArrayList());
                        ((List) ((HashMap) rVar2.f83210e).get(Integer.valueOf(rVar2.f83211f))).add(r1VarB);
                    }
                }
            }
        }
        if (this.f83166d.f83215j) {
            ((rd5.t0) rd5.t0.f344539d).j(this.f83166d.f83209d, 1000L);
        }
    }
}
