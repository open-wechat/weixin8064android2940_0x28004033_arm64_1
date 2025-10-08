package kv3;

import com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AdAlphaPlayerView f294291d;

    public g(AdAlphaPlayerView adAlphaPlayerView) {
        this.f294291d = adAlphaPlayerView;
    }

    @Override // java.lang.Runnable
    public void run() {
        AdAlphaPlayerView adAlphaPlayerView = this.f294291d;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView$15");
        try {
            int i16 = AdAlphaPlayerView.f153693u;
            SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
            e4 e4Var = adAlphaPlayerView.f153707t;
            SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
            e4Var.d();
            SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
            e4 e4Var2 = adAlphaPlayerView.f153707t;
            SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
            e4Var2.c(0L, 500L);
            m2.j("AdAlphaPlayerView", "startTimer", null);
        } catch (Throwable th6) {
            m2.e("AdAlphaPlayerView", "startTimer error is " + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView$15");
    }
}
