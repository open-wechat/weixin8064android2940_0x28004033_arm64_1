package kv3;

import com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AdAlphaPlayerView f294292d;

    public h(AdAlphaPlayerView adAlphaPlayerView) {
        this.f294292d = adAlphaPlayerView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView$16");
        try {
            AdAlphaPlayerView adAlphaPlayerView = this.f294292d;
            int i16 = AdAlphaPlayerView.f153693u;
            SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
            e4 e4Var = adAlphaPlayerView.f153707t;
            SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
            e4Var.d();
            m2.j("AdAlphaPlayerView", "stopTimer", null);
        } catch (Throwable th6) {
            m2.e("AdAlphaPlayerView", "stopTimer error is " + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView$16");
    }
}
