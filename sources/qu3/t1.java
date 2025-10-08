package qu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Set;

/* loaded from: classes4.dex */
public class t1 implements mx3.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f340381a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f340382b;

    public t1(String str, String str2) {
        this.f340381a = str;
        this.f340382b = str2;
    }

    @Override // mx3.e0
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper$4");
        Set setA = x1.a();
        String str2 = this.f340381a;
        setA.remove(str2);
        m2.j("TimeLineAdPreloadHelper", this.f340382b + " [landingPageImg] succ, url=" + str2, null);
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper$4");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper$4");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper$4");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper$4");
        Set setA = x1.a();
        String str = this.f340381a;
        setA.remove(str);
        m2.j("TimeLineAdPreloadHelper", this.f340382b + " [landingPageImg] failed, url=" + str, null);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper$4");
    }
}
