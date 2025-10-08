package iv3;

import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes4.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AdAttitudePlayView f272810d;

    public h(AdAttitudePlayView adAttitudePlayView) {
        this.f272810d = adAttitudePlayView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView$2");
        int i16 = AdAttitudePlayView.F;
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
        MMPAGView mMPAGView = this.f272810d.f153632d;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
        mMPAGView.g();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView$2");
    }
}
