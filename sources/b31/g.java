package b31;

import com.tencent.mm.plugin.appbrand.report.quality.QualitySessionRuntime;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f11510d;

    public g(a aVar) {
        this.f11510d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        a aVar = this.f11510d;
        QualitySessionRuntime qualitySessionRuntimeB = com.tencent.mm.plugin.appbrand.report.quality.c.b(aVar.M(), true);
        if (qualitySessionRuntimeB == null) {
            m2.s("MicroMsg.AppBrandGameServiceLogicImpWC", "get session failed for appid: %s", aVar.M());
            return;
        }
        String str = qualitySessionRuntimeB.f83042d;
        m2.j("MicroMsg.AppBrandGameServiceLogicImpWC", "provide instanceId: %s", str);
        aVar.N().f28912a.notifySetInstanceId(str);
    }
}
