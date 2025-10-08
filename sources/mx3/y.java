package mx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f307673d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f307674e;

    public y(z zVar, String str) {
        this.f307674e = zVar;
        this.f307673d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadFileHelper$2$3");
        e0 e0Var = this.f307674e.f307678a;
        if (e0Var != null) {
            e0Var.b(this.f307673d);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadFileHelper$2$3");
    }
}
