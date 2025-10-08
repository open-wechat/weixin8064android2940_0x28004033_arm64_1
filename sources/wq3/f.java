package wq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import mx3.e0;

/* loaded from: classes3.dex */
public class f implements e0 {

    /* renamed from: a */
    public final /* synthetic */ String f394316a;

    public f(g gVar, String str) {
        this.f394316a = str;
    }

    @Override // mx3.e0
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.animproxy.scene.RandomSpriteAnimScene$2");
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.animproxy.scene.RandomSpriteAnimScene$2");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.animproxy.scene.RandomSpriteAnimScene$2");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.animproxy.scene.RandomSpriteAnimScene$2");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.animproxy.scene.RandomSpriteAnimScene$2");
        m2.e("RandomSpriteAnimScene", "doDownloadSpriteImg img err, url=" + this.f394316a, null);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.animproxy.scene.RandomSpriteAnimScene$2");
    }
}
