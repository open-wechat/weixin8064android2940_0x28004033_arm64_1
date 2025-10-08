package qu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class u1 implements mx3.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f340385a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f340386b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f340387c;

    public u1(String str, String str2, String str3) {
        this.f340385a = str;
        this.f340386b = str2;
        this.f340387c = str3;
    }

    @Override // mx3.e0
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper$5");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f340385a);
        sb6.append(" [cdn] succ, snsId=");
        sb6.append(this.f340386b);
        sb6.append(", url=");
        String str2 = this.f340387c;
        sb6.append(str2);
        m2.j("TimeLineAdPreloadHelper", sb6.toString(), null);
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
        x1.f340398b.remove(str2);
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper$5");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper$5");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper$5");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper$5");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f340385a);
        sb6.append(" [cdn] failed, snsId=");
        sb6.append(this.f340386b);
        sb6.append(", url=");
        String str = this.f340387c;
        sb6.append(str);
        m2.e("TimeLineAdPreloadHelper", sb6.toString(), null);
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
        x1.f340398b.remove(str);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper$5");
    }
}
