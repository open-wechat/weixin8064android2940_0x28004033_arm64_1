package n04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public t64.k f307988a;

    /* renamed from: b, reason: collision with root package name */
    public final x0 f307989b;

    /* renamed from: c, reason: collision with root package name */
    public String f307990c;

    public b(t64.k downloader) {
        kotlin.jvm.internal.o.g(downloader, "downloader");
        this.f307988a = downloader;
        this.f307989b = y0.b();
        this.f307990c = this.f307988a.f361799u;
    }

    public final t64.k a() {
        SnsMethodCalculate.markStartTimeMs("getDownloader", "com.tencent.mm.plugin.sns.ui.video.FlexibleDownloadWrapper");
        t64.k kVar = this.f307988a;
        SnsMethodCalculate.markEndTimeMs("getDownloader", "com.tencent.mm.plugin.sns.ui.video.FlexibleDownloadWrapper");
        return kVar;
    }
}
