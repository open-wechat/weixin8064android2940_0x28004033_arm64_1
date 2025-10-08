package bv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public class w implements mx3.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ qv3.c f18350a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f18351b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f18352c;

    public w(qv3.c cVar, String str, float f16) {
        this.f18350a = cVar;
        this.f18351b = str;
        this.f18352c = f16;
    }

    @Override // mx3.e0
    public void b(String str) {
        qv3.c cVar = this.f18350a;
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader$5");
        try {
            cVar.hashCode();
            z.b(cVar, str, this.f18352c);
        } catch (Throwable th6) {
            m2.e("SnsAd.AdImageLoader", "loadImageByCdn, onDownloaded, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader$5");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader$5");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader$5");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader$5");
        m2.e("SnsAd.AdImageLoader", "onDownloadError, hash=" + this.f18350a.hashCode() + ", url=" + this.f18351b, null);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader$5");
    }
}
