package mx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.Result;

/* loaded from: classes3.dex */
public final class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f307625d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f307626e;

    public p0(kotlinx.coroutines.q qVar, String str) {
        this.f307625d = qVar;
        this.f307626e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper2$downloadImg$2$1$onDownloaded$1");
        Result.Companion companion = Result.INSTANCE;
        this.f307625d.resumeWith(Result.m311constructorimpl(com.tencent.mm.sdk.platformtools.x.F(this.f307626e, null)));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper2$downloadImg$2$1$onDownloaded$1");
    }
}
