package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.Result;

/* loaded from: classes4.dex */
public final class i3 implements mx3.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f313687a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f313688b;

    public i3(String str, kotlinx.coroutines.q qVar) {
        this.f313687a = str;
        this.f313688b = qVar;
    }

    @Override // mx3.e0
    public void b(String path) {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$downloadImgWithPath$2$1");
        kotlin.jvm.internal.o.g(path, "path");
        ((kotlinx.coroutines.r) this.f313688b).resumeWith(Result.m311constructorimpl(path));
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$downloadImgWithPath$2$1");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$downloadImgWithPath$2$1");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$downloadImgWithPath$2$1");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$downloadImgWithPath$2$1");
        n3.f313769a.c();
        com.tencent.mm.sdk.platformtools.m2.e("AdQrClickHelper", "res " + this.f313687a + "  failed!", null);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$downloadImgWithPath$2$1");
    }
}
