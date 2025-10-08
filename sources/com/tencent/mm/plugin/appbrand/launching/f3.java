package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes8.dex */
public class f3 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f79720d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ QualitySession f79721e;

    public f3(String str, QualitySession qualitySession) {
        this.f79720d = str;
        this.f79721e = qualitySession;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        com.tencent.mm.plugin.appbrand.task.e eVar;
        he.d dVar = he.d.f260741a;
        String instanceId = this.f79720d;
        he.c cVarB = dVar.b(instanceId, false);
        if (cVarB instanceof i91.c) {
            ((i91.c) cVarB).b(this.f79721e);
        }
        dVar.a(instanceId);
        u uVar = u.f80345a;
        kotlin.jvm.internal.o.g(instanceId, "instanceId");
        s sVar = new s(instanceId);
        zc1.m mVar = u.f80346b;
        mVar.d(sVar);
        t tVar = new t(instanceId);
        zc1.m mVar2 = u.f80347c;
        mVar2.d(tVar);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCgiPrefetchBeforeLaunch", "releaseByInstanceId: single tasks remaining size = " + mVar.size(), null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCgiPrefetchBeforeLaunch", "releaseByInstanceId: batch tasks remaining size = " + mVar2.size(), null);
        x2 x2VarK = x2.k(instanceId, true);
        CountDownLatch countDownLatch = (CountDownLatch) ((ConcurrentHashMap) pb.F).get(instanceId);
        if (countDownLatch != null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.PrepareStepCheckLaunchInfo", "killByInstanceId instance:" + instanceId, null);
            countDownLatch.countDown();
        }
        if (x2VarK != null) {
            String str = x2VarK.f80462r;
            WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfo = x2VarK.C;
            com.tencent.mm.plugin.appbrand.y5.b(23, str, wxaAttributes$WxaVersionInfo == null ? 0 : wxaAttributes$WxaVersionInfo.f73023d, x2VarK.f80464s, x2VarK.D);
        }
        if (com.tencent.mm.plugin.appbrand.task.s0.B().d(instanceId) == null && (eVar = (com.tencent.mm.plugin.appbrand.task.e) bv4.n0.c(com.tencent.mm.plugin.appbrand.task.e.class)) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppLaunchPrepareProcess[applaunch]", "AutoReleaseTimer timeout, remove LaunchParcel in AppBrandLaunchParcelStoreService for instanceId:%s", instanceId);
            eVar.getClass();
            com.tencent.mm.plugin.appbrand.task.e.aa(eVar, instanceId, null, 2, null);
        }
        return false;
    }
}
