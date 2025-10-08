package qu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class v1 implements mx3.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f340391a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f340392b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f340393c;

    public v1(String str, String str2, String str3) {
        this.f340391a = str;
        this.f340392b = str2;
        this.f340393c = str3;
    }

    @Override // mx3.e0
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper$6");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f340391a);
        sb6.append(" [http] succ, snsId=");
        sb6.append(this.f340392b);
        sb6.append(", url=");
        String str2 = this.f340393c;
        sb6.append(str2);
        m2.j("TimeLineAdPreloadHelper", sb6.toString(), null);
        x1.a().remove(str2);
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper$6");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper$6");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper$6");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper$6");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f340391a);
        sb6.append(" [http] failed, snsId=");
        sb6.append(this.f340392b);
        sb6.append(", url=");
        String str = this.f340393c;
        sb6.append(str);
        m2.e("TimeLineAdPreloadHelper", sb6.toString(), null);
        x1.a().remove(str);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper$6");
    }
}
