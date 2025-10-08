package wx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class y implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ z f418042d;

    public y(z zVar) {
        this.f418042d = zVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView$3$1");
        z zVar = this.f418042d;
        zVar.f418045f.W.d(zVar.f418044e);
        m2.j("SphereImageView.SphereView", "onUpdateImage, isAvailable=" + zVar.f418045f.isAvailable(), null);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView$3$1");
    }
}
