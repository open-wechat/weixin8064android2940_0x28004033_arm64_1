package mx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x3;
import r90.s3;

/* loaded from: classes4.dex */
public class r implements s3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f307633a;

    public r(u uVar) {
        this.f307633a = uVar;
    }

    @Override // r90.s3
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadCDNFileTask$1");
        if (u.a(this.f307633a) != null) {
            x3.h(new q(this));
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadCDNFileTask$1");
    }

    @Override // r90.s3
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadCDNFileTask$1");
        String strC = w4.c(a3.f181960a);
        StringBuilder sb6 = new StringBuilder("onDownloadError, netType=");
        sb6.append(strC);
        sb6.append(", url=");
        u uVar = this.f307633a;
        sb6.append(uVar.f307606a);
        m2.e("MicroMsg.AdLandingPageDownloadCDNFileTask", sb6.toString(), null);
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadCDNFileTask");
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadCDNFileTask");
        uVar.b(uVar.f307645h);
        if (u.a(uVar) != null) {
            x3.h(new p(this));
        }
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadCDNFileTask$1");
    }
}
