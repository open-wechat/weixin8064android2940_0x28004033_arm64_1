package kv3;

import com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.f0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayerListener;

/* loaded from: classes4.dex */
public class j implements ITPPlayerListener.IOnStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y64.c f294294d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AdAlphaPlayerView f294295e;

    public j(AdAlphaPlayerView adAlphaPlayerView, y64.c cVar) {
        this.f294295e = adAlphaPlayerView;
        this.f294294d = cVar;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnStateChangeListener
    public void onStateChange(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onStateChange", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView$2");
        w.e("AdAlphaPlayerView", "onStateChange() called with: preState = [" + i16 + "], curState = [" + i17 + "]");
        AdAlphaPlayerView adAlphaPlayerView = this.f294295e;
        if (AdAlphaPlayerView.a(adAlphaPlayerView) != null) {
            ((f0) AdAlphaPlayerView.a(adAlphaPlayerView)).getClass();
            SnsMethodCalculate.markStartTimeMs("onPlayerStateChange", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$startPrepare$2");
            SnsMethodCalculate.markEndTimeMs("onPlayerStateChange", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$startPrepare$2");
        }
        if (i17 == 4) {
            try {
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
                boolean z16 = adAlphaPlayerView.f153702o;
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
                if (z16) {
                    ((y64.f0) this.f294294d).start();
                }
            } catch (Throwable th6) {
                m2.e("AdAlphaPlayerView", "try start error", th6);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onStateChange", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView$2");
    }
}
