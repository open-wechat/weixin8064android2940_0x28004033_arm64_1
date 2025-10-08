package kv3;

import com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.g0;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import y64.f0;

/* loaded from: classes4.dex */
public class i implements d4 {

    /* renamed from: d */
    public final /* synthetic */ AdAlphaPlayerView f294293d;

    public i(AdAlphaPlayerView adAlphaPlayerView) {
        this.f294293d = adAlphaPlayerView;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        AdAlphaPlayerView adAlphaPlayerView = this.f294293d;
        SnsMethodCalculate.markStartTimeMs("onTimerExpired", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView$1");
        try {
            if (adAlphaPlayerView.f153706s == null) {
                m2.e("AdAlphaPlayerView", "onTimerExpired, mProgressListener is null", null);
                SnsMethodCalculate.markEndTimeMs("onTimerExpired", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView$1");
                return false;
            }
            y64.c cVar = adAlphaPlayerView.f153695e;
            if (cVar != null) {
                long currentPositionMs = ((f0) cVar).getCurrentPositionMs();
                m2.j("AdAlphaPlayerView", "onTimerExpired, onPlayProgress is " + currentPositionMs, null);
                ((g0) adAlphaPlayerView.f153706s).a(currentPositionMs);
            } else {
                m2.s("AdAlphaPlayerView", "onTimerExpired, mPlayer is null, may be created timeout", null);
            }
            SnsMethodCalculate.markEndTimeMs("onTimerExpired", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView$1");
            return true;
        } catch (Throwable th6) {
            m2.e("AdAlphaPlayerView", "onTimerExpired error is " + th6, null);
            SnsMethodCalculate.markEndTimeMs("onTimerExpired", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView$1");
            return false;
        }
    }
}
