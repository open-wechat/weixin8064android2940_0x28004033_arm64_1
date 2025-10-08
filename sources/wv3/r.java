package wv3;

import com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShakeCoverView f417627d;

    public r(ShakeCoverView shakeCoverView) {
        this.f417627d = shakeCoverView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView$1");
        ShakeCoverView shakeCoverView = this.f417627d;
        ShakeCoverView.a(shakeCoverView).setPath("assets://sns/sns_ad_shake_icon_anim.pag");
        ShakeCoverView.a(shakeCoverView).setScaleMode(3);
        ShakeCoverView.a(shakeCoverView).setRepeatCount(0);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView$1");
    }
}
