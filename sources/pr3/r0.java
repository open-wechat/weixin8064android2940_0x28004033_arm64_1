package pr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public final class r0 implements mx3.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u0 f330363a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f330364b;

    public r0(u0 u0Var, String str) {
        this.f330363a = u0Var;
        this.f330364b = str;
    }

    @Override // mx3.e0
    public void b(String path) {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenVideoHelper$initThumbResource$1");
        kotlin.jvm.internal.o.g(path, "path");
        u0 u0Var = this.f330363a;
        u0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getPageParam", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenVideoHelper");
        SnsMethodCalculate.markEndTimeMs("getPageParam", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenVideoHelper");
        q84 q84VarE = u0Var.f330384e.e();
        u0Var.d(q84VarE != null ? q84VarE.f408104i : null, this.f330364b, true);
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenVideoHelper$initThumbResource$1");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenVideoHelper$initThumbResource$1");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenVideoHelper$initThumbResource$1");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenVideoHelper$initThumbResource$1");
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenVideoHelper$initThumbResource$1");
    }
}
