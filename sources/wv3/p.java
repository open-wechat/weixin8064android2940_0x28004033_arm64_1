package wv3;

import com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShakeCardAnimView f417626d;

    public p(ShakeCardAnimView shakeCardAnimView) {
        this.f417626d = shakeCardAnimView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView$3");
        try {
            ShakeCardAnimView.a(this.f417626d).g();
        } catch (Throwable th6) {
            m2.e("ShakeCardAnimView", "startPAGAnim, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView$3");
    }
}
