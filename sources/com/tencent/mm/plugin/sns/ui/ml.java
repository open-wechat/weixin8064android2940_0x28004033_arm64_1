package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerVideoView;

/* loaded from: classes4.dex */
public class ml implements com.tencent.mm.ui.tools.i3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ nl f159929a;

    public ml(nl nlVar) {
        this.f159929a = nlVar;
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$15$1");
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$15$1");
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationEnd() {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$15$1");
        nl nlVar = this.f159929a;
        if (!SnsOnlineVideoActivity.K6(nlVar.f160033d).f156718u1) {
            final OnlineVideoView onlineVideoViewK6 = SnsOnlineVideoActivity.K6(nlVar.f160033d);
            onlineVideoViewK6.getClass();
            SnsMethodCalculate.markStartTimeMs("hideFrameViewOnceRendered", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = onlineVideoViewK6.B;
            if (w3Var instanceof ThumbPlayerVideoView) {
                ThumbPlayerVideoView thumbPlayerVideoView = (ThumbPlayerVideoView) w3Var;
                di5.a aVar = new di5.a() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView$$b
                    @Override // di5.a
                    public final Object invoke() {
                        int i16 = OnlineVideoView.f156694a2;
                        OnlineVideoView onlineVideoView = onlineVideoViewK6;
                        onlineVideoView.getClass();
                        SnsMethodCalculate.markStartTimeMs("lambda$hideFrameViewOnceRendered$0", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        onlineVideoView.F.setImageBitmap(null);
                        onlineVideoView.F.setVisibility(8);
                        SnsMethodCalculate.markEndTimeMs("lambda$hideFrameViewOnceRendered$0", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        return null;
                    }
                };
                thumbPlayerVideoView.getClass();
                thumbPlayerVideoView.f164607q.f208637c = aVar;
            } else {
                onlineVideoViewK6.postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView$$c
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i16 = OnlineVideoView.f156694a2;
                        OnlineVideoView onlineVideoView = onlineVideoViewK6;
                        onlineVideoView.getClass();
                        SnsMethodCalculate.markStartTimeMs("lambda$hideFrameViewOnceRendered$1", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        onlineVideoView.F.setImageBitmap(null);
                        onlineVideoView.F.setVisibility(8);
                        SnsMethodCalculate.markEndTimeMs("lambda$hideFrameViewOnceRendered$1", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    }
                }, 50L);
            }
            SnsMethodCalculate.markEndTimeMs("hideFrameViewOnceRendered", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        }
        if (SnsOnlineVideoActivity.K6(nlVar.f160033d) != null) {
            SnsOnlineVideoActivity snsOnlineVideoActivity = nlVar.f160033d;
            SnsMethodCalculate.markStartTimeMs("access$3300", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
            boolean z16 = snsOnlineVideoActivity.K;
            SnsMethodCalculate.markEndTimeMs("access$3300", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
            if (z16) {
                SnsOnlineVideoActivity.K6(nlVar.f160033d).H();
            } else {
                SnsOnlineVideoActivity.K6(nlVar.f160033d).z();
            }
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$15$1");
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationStart() {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$15$1");
        SnsOnlineVideoActivity.K6(this.f159929a.f160033d).F.setVisibility(0);
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$15$1");
    }
}
