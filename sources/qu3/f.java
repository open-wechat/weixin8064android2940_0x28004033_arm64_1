package qu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.Result;

/* loaded from: classes3.dex */
public final class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ kotlinx.coroutines.q f340300d;

    /* renamed from: e */
    public final /* synthetic */ String f340301e;

    public f(kotlinx.coroutines.q qVar, String str) {
        this.f340300d = qVar;
        this.f340301e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper$downloadImg$2$1$callback$1$onDownloaded$1");
        Result.Companion companion = Result.INSTANCE;
        this.f340300d.resumeWith(Result.m311constructorimpl(com.tencent.mm.sdk.platformtools.x.F(this.f340301e, null)));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper$downloadImg$2$1$callback$1$onDownloaded$1");
    }
}
