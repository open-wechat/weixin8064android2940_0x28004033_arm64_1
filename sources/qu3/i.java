package qu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.Result;

/* loaded from: classes3.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f340319d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f340320e;

    public i(kotlinx.coroutines.q qVar, String str) {
        this.f340319d = qVar;
        this.f340320e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper$downloadImg$3$1$onDownloaded$1");
        Result.Companion companion = Result.INSTANCE;
        this.f340319d.resumeWith(Result.m311constructorimpl(com.tencent.mm.sdk.platformtools.x.F(this.f340320e, null)));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper$downloadImg$3$1$onDownloaded$1");
    }
}
