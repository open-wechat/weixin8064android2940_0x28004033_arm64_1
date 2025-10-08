package mx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f307652d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f307653e;

    public v(e0 e0Var, String str) {
        this.f307652d = e0Var;
        this.f307653e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadFileHelper$1");
        e0 e0Var = this.f307652d;
        if (e0Var != null) {
            e0Var.b(this.f307653e);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadFileHelper$1");
    }
}
