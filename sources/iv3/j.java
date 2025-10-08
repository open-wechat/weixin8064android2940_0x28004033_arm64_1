package iv3;

import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class j implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final /* synthetic */ AdAttitudePlayView f272835d;

    public j(AdAttitudePlayView adAttitudePlayView) {
        this.f272835d = adAttitudePlayView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView$4");
        AdAttitudePlayView adAttitudePlayView = this.f272835d;
        adAttitudePlayView.getViewTreeObserver().removeOnPreDrawListener(this);
        adAttitudePlayView.c();
        SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView$4");
        return true;
    }
}
