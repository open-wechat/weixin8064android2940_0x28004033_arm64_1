package wv3;

import com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShakeCoverView f417630d;

    public v(ShakeCoverView shakeCoverView) {
        this.f417630d = shakeCoverView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView$5");
        int i16 = ShakeCoverView.C;
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
        ShakeCoverView shakeCoverView = this.f417630d;
        boolean z16 = shakeCoverView.f154051p;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
        if (z16) {
            m2.s("ShakeCoverView", "do startShakeAnim, isDestroyed", null);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView$5");
        } else {
            m2.j("ShakeCoverView", "do startShakeAnim", null);
            ShakeCoverView.a(shakeCoverView).g();
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView$5");
        }
    }
}
