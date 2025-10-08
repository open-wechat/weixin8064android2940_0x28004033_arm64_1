package wx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q f418018d;

    public p(q qVar) {
        this.f418018d = qVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader$1$1");
        q qVar = this.f418018d;
        u uVar = qVar.f418023e.f418037a;
        if (uVar != null) {
            uVar.a(false, "onDownloadError", null, qVar.f418019a);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader$1$1");
    }
}
