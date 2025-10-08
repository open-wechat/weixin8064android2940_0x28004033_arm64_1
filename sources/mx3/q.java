package mx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class q implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r f307631d;

    public q(r rVar) {
        this.f307631d = rVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadCDNFileTask$1$2");
        r rVar = this.f307631d;
        t tVarA = u.a(rVar.f307633a);
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadCDNFileTask");
        String str = rVar.f307633a.f307645h;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadCDNFileTask");
        c0 c0Var = (c0) tVarA;
        c0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadFileHelper$5");
        String str2 = c0Var.f307518b;
        m2.j("MicroMsg.AdLandingPageDownloadFileHelper", " download success for cdn file %s, path %s", str2, str);
        c0Var.f307517a.b(c0Var.f307520d);
        if (c0Var.f307519c == 0) {
            qu3.t.b(0, 1, 1, str2);
            or3.d.d("AdLandingPageDownloadFileHelper_CDN", str2, str);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadFileHelper$5");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadCDNFileTask$1$2");
    }
}
