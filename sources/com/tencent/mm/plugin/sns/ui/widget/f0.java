package com.tencent.mm.plugin.sns.ui.widget;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class f0 implements kv3.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsAdBreakFrameVideoView f161267a;

    public f0(SnsAdBreakFrameVideoView snsAdBreakFrameVideoView) {
        this.f161267a = snsAdBreakFrameVideoView;
    }

    public void a(View playerView, String reason) {
        SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$startPrepare$2");
        kotlin.jvm.internal.o.g(playerView, "playerView");
        kotlin.jvm.internal.o.g(reason, "reason");
        playerView.toString();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1913, 1);
        pw3.d0.b("break_video_error_info", "0", 0, 0, reason);
        SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$startPrepare$2");
    }

    public void b(int i16) {
        SnsMethodCalculate.markStartTimeMs("onStatusChanged", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$startPrepare$2");
        if (i16 == 5) {
            int i17 = SnsAdBreakFrameVideoView.f160931u;
            SnsMethodCalculate.markStartTimeMs("access$get_completionFlow$p", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
            kotlinx.coroutines.flow.h2 h2Var = this.f161267a.f160945t;
            SnsMethodCalculate.markEndTimeMs("access$get_completionFlow$p", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
            ((kotlinx.coroutines.flow.p2) h2Var).e(Boolean.TRUE);
        }
        SnsMethodCalculate.markEndTimeMs("onStatusChanged", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$startPrepare$2");
    }
}
