package wu3;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes4.dex */
public final class e1 implements d4 {

    /* renamed from: d */
    public final /* synthetic */ h1 f417363d;

    public e1(h1 h1Var) {
        this.f417363d = h1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0038  */
    @Override // com.tencent.mm.sdk.platformtools.d4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTimerExpired() {
        /*
            r9 = this;
            java.lang.String r0 = "onTimerExpired"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic$mVideoPlayUpdateTimer$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = "access$getMVideoContainer$p"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            wu3.h1 r4 = r9.f417363d
            android.view.ViewGroup r5 = r4.f417391e
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            java.lang.String r2 = "getVideoViewInContainer"
            java.lang.String r6 = "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager$Companion"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r6)
            boolean r7 = bv3.y0.e(r5)
            r8 = 0
            if (r7 == 0) goto L38
            if (r5 == 0) goto L2c
            r7 = 0
            android.view.View r5 = r5.getChildAt(r7)
            goto L2d
        L2c:
            r5 = r8
        L2d:
            boolean r7 = r5 instanceof com.tencent.mm.plugin.sns.ui.OnlineVideoView
            if (r7 == 0) goto L38
            r8 = r5
            com.tencent.mm.plugin.sns.ui.OnlineVideoView r8 = (com.tencent.mm.plugin.sns.ui.OnlineVideoView) r8
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r6)
            goto L3b
        L38:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r6)
        L3b:
            if (r8 == 0) goto L5e
            java.lang.String r2 = "access$getMVideoPlayUpdateCallback$p"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            di5.p r4 = r4.f417405s
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            if (r4 == 0) goto L5e
            int r2 = r8.getCurrentPosition()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r3 = r8.getDuration()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            wu3.d1 r4 = (wu3.d1) r4
            r4.invoke(r2, r3)
        L5e:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: wu3.e1.onTimerExpired():boolean");
    }
}
