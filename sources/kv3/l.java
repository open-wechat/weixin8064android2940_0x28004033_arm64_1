package kv3;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;
import pw3.d0;
import rd5.t0;
import y64.f0;

/* loaded from: classes4.dex */
public class l implements ITPPlayerListener.IOnErrorListener {

    /* renamed from: d */
    public final /* synthetic */ AdAlphaPlayerView f294297d;

    public l(AdAlphaPlayerView adAlphaPlayerView) {
        this.f294297d = adAlphaPlayerView;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnErrorListener
    public void onError(ITPPlayer iTPPlayer, int i16, int i17, long j16, long j17) {
        SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView$3");
        w.b("AdAlphaPlayerView", "onError() called with: player = [" + iTPPlayer + "], errorType = [" + i16 + "], errorCode = [" + i17 + "], arg1 = [" + j16 + "], arg2 = [" + j17 + "]");
        g0.INSTANCE.y(1913, 3);
        StringBuilder sb6 = new StringBuilder("arg1=");
        sb6.append(j16);
        sb6.append("|arg2=");
        sb6.append(j17);
        sb6.append("|");
        AdAlphaPlayerView adAlphaPlayerView = this.f294297d;
        int i18 = AdAlphaPlayerView.f153693u;
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        String str = adAlphaPlayerView.f153704q;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        sb6.append(str);
        d0.b("break_video_error_info", "1", i16, i17, sb6.toString());
        ((t0) t0.f344539d).B(new k(this));
        this.f294297d.h();
        AdAlphaPlayerView adAlphaPlayerView2 = this.f294297d;
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        v vVar = adAlphaPlayerView2.f153694d;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        if (vVar != null) {
            AdAlphaPlayerView adAlphaPlayerView3 = this.f294297d;
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
            v vVar2 = adAlphaPlayerView3.f153694d;
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
            vVar2.d();
        }
        try {
            y64.c cVar = this.f294297d.f153695e;
            if (cVar != null) {
                ((f0) cVar).stopAsync();
                ((f0) this.f294297d.f153695e).release();
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView$3");
    }
}
