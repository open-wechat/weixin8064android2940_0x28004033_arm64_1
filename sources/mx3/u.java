package mx3;

import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.vfs.w6;

/* loaded from: classes4.dex */
public class u extends o {

    /* renamed from: f, reason: collision with root package name */
    public final String f307643f;

    /* renamed from: g, reason: collision with root package name */
    public final String f307644g;

    /* renamed from: h, reason: collision with root package name */
    public final String f307645h;

    /* renamed from: i, reason: collision with root package name */
    public final int f307646i;

    /* renamed from: j, reason: collision with root package name */
    public final t f307647j;

    public u(String str, String str2, String str3, int i16, t tVar) {
        w6.v(str2);
        this.f307606a = str;
        this.f307643f = str2;
        this.f307644g = str3;
        this.f307645h = str2 + str3;
        this.f307646i = i16;
        this.f307647j = tVar;
    }

    public static /* synthetic */ t a(u uVar) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadCDNFileTask");
        t tVar = uVar.f307647j;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadCDNFileTask");
        return tVar;
    }

    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("delErrFile", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadCDNFileTask");
        try {
            String str2 = "0";
            int i16 = 0;
            if (w6.k(str)) {
                str2 = "1";
                if (w6.h(str)) {
                    m2.e("MicroMsg.AdLandingPageDownloadCDNFileTask", "delErrFile, succ", null);
                    i16 = 1;
                } else {
                    m2.e("MicroMsg.AdLandingPageDownloadCDNFileTask", "delErrFile, failed", null);
                }
            } else {
                m2.e("MicroMsg.AdLandingPageDownloadCDNFileTask", "delErrFile, file not exists", null);
            }
            String strC = w4.c(a3.f181960a);
            pw3.d0.a("sight_del_err_file", str2, this.f307646i, i16, "cdn|" + strC);
        } catch (Throwable th6) {
            m2.e("MicroMsg.AdLandingPageDownloadCDNFileTask", "delErrFile, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("delErrFile", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadCDNFileTask");
    }

    @Override // android.os.AsyncTask
    public Object doInBackground(Object[] objArr) {
        SnsMethodCalculate.markStartTimeMs("doInBackground", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadCDNFileTask");
        SnsMethodCalculate.markStartTimeMs("doInBackground", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadCDNFileTask");
        try {
            AdLandingPagesProxy.getInstance().downloadLandingPagesCDNFile(this.f307643f, this.f307644g, this.f307606a, this.f307646i, new r(this));
        } catch (Exception e16) {
            m2.e("MicroMsg.AdLandingPageDownloadCDNFileTask", "doInBackground exp, netType=" + w4.c(a3.f181960a) + ", exp=" + e16.toString() + ", url=" + this.f307606a, null);
            b(this.f307645h);
            x3.h(new s(this));
        }
        SnsMethodCalculate.markEndTimeMs("doInBackground", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadCDNFileTask");
        SnsMethodCalculate.markEndTimeMs("doInBackground", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadCDNFileTask");
        return null;
    }
}
