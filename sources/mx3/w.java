package mx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class w implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ z f307656d;

    public w(z zVar) {
        this.f307656d = zVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadFileHelper$2$1");
        e0 e0Var = this.f307656d.f307678a;
        if (e0Var != null) {
            e0Var.c();
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadFileHelper$2$1");
    }
}
