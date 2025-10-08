package com.tencent.mm.plugin.appbrand.report.quality;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import wq4.p17;

/* loaded from: classes8.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f83094d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.report.i f83095e;

    public e(String str, com.tencent.mm.plugin.appbrand.report.i iVar) {
        this.f83094d = str;
        this.f83095e = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.appbrand.report.i iVar;
        int i16;
        QualitySessionRuntime qualitySessionRuntimeB = c.b(this.f83094d, true);
        n nVar = null;
        if (qualitySessionRuntimeB == null || (iVar = this.f83095e) == null) {
            m2.j("MicroMsg.AppBrandQualitySystem", "hy: not need do sample", null);
            return;
        }
        p17 p17Var = iVar.f82786c;
        if (p17Var == null || (i16 = p17Var.f406980d) == 0) {
            return;
        }
        m2.j("MicroMsg.AppBrandQualitySystem", "hy: need do sample, type: %d, sampleInterval: %d", Integer.valueOf(i16), Integer.valueOf(this.f83095e.f82786c.f406981e));
        int i17 = this.f83095e.f82786c.f406980d;
        n nVar2 = n.NewFull;
        n nVar3 = n.NewLight;
        n nVar4 = n.Full;
        n nVar5 = n.Light;
        if (i17 == 1) {
            nVar = nVar5;
        } else if (i17 == 2) {
            nVar = nVar4;
        } else if (i17 == 3) {
            nVar = nVar3;
        } else if (i17 != 4) {
            m2.e("MicroMsg.AppBrandQualitySystem", "hy: invalid type!!", null);
        } else {
            nVar = nVar2;
        }
        if (nVar == nVar5 || nVar == nVar4) {
            qualitySessionRuntimeB.f83062z.c(qualitySessionRuntimeB, this.f83095e.f82786c.f406981e, nVar, true);
            return;
        }
        if (nVar == nVar3 || nVar == nVar2) {
            r rVar = qualitySessionRuntimeB.f83062z;
            int i18 = this.f83095e.f82786c.f406981e;
            if (rVar.f83213h == null) {
                rVar.f83213h = qualitySessionRuntimeB;
            }
            rVar.f83215j = true;
            rVar.f83208c.f83175d = i18 * 1000;
            rVar.f83210e = new HashMap();
            ((rd5.t0) rd5.t0.f344539d).g(rVar.f83209d);
            rd5.u0 u0Var = rd5.t0.f344539d;
            p pVar = rVar.f83208c;
            ((rd5.t0) u0Var).j(pVar, pVar.f83175d);
        }
    }
}
