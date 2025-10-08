package com.tencent.mm.plugin.sns.ui.widget;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.y3;

/* loaded from: classes4.dex */
public final class y0 implements wz3.x0 {

    /* renamed from: d, reason: collision with root package name */
    public final SnsAdTimelineVideoView f161446d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f161447e;

    public y0(SnsAdTimelineVideoView videoView) {
        kotlin.jvm.internal.o.g(videoView, "videoView");
        this.f161446d = videoView;
        this.f161447e = oh5.h.a(u0.f161408d);
    }

    @Override // wz3.x0
    public Object a(String str, FrameLayout.LayoutParams layoutParams, String str2, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("prepare", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy");
        SnsAdTimelineVideoView snsAdTimelineVideoView = this.f161446d;
        snsAdTimelineVideoView.getClass();
        SnsMethodCalculate.markStartTimeMs("isPrepared", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoView");
        boolean z16 = snsAdTimelineVideoView.C;
        SnsMethodCalculate.markEndTimeMs("isPrepared", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoView");
        if (z16) {
            oh5.f0 f0Var = oh5.f0.f319900a;
            SnsMethodCalculate.markEndTimeMs("prepare", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy");
            return f0Var;
        }
        Object objC = y3.c(10000L, new x0(this, str, null), continuation);
        SnsMethodCalculate.markEndTimeMs("prepare", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy");
        return objC;
    }

    @Override // wz3.x0
    public void b(FrameLayout.LayoutParams layoutParams) {
        SnsMethodCalculate.markStartTimeMs("updateLayoutParams", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy");
        SnsMethodCalculate.markEndTimeMs("updateLayoutParams", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy");
    }

    @Override // wz3.x0
    public Object d(long j16, boolean z16, di5.a aVar, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("seek", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy");
        SnsAdTimelineVideoView snsAdTimelineVideoView = this.f161446d;
        snsAdTimelineVideoView.getClass();
        SnsMethodCalculate.markStartTimeMs("seekTo", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoView");
        snsAdTimelineVideoView.k((int) j16, true);
        SnsMethodCalculate.markEndTimeMs("seekTo", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoView");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("seek", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy");
        return f0Var;
    }

    @Override // wz3.x0
    public kotlinx.coroutines.flow.m2 getCompletionFlow() {
        SnsMethodCalculate.markStartTimeMs("getCompletionFlow", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy");
        kotlinx.coroutines.flow.m2 m2Var = (kotlinx.coroutines.flow.m2) ((oh5.n) this.f161447e).getValue();
        SnsMethodCalculate.markEndTimeMs("getCompletionFlow", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy");
        return m2Var;
    }

    @Override // wz3.x0
    public long getCurrentPosInMills() {
        SnsMethodCalculate.markStartTimeMs("getCurrentPosInMills", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy");
        long currentPositionMs = this.f161446d.getCurrentPositionMs();
        SnsMethodCalculate.markEndTimeMs("getCurrentPosInMills", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy");
        return currentPositionMs;
    }

    @Override // wz3.x0
    public long getDurationMs() {
        SnsMethodCalculate.markStartTimeMs("getDurationMs", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy");
        long durationMs = this.f161446d.getDurationMs();
        SnsMethodCalculate.markEndTimeMs("getDurationMs", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy");
        return durationMs;
    }

    @Override // wz3.x0
    public void pause() {
        SnsMethodCalculate.markStartTimeMs("pause", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy");
        SnsAdTimelineVideoView snsAdTimelineVideoView = this.f161446d;
        snsAdTimelineVideoView.getClass();
        SnsMethodCalculate.markStartTimeMs("pause", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoView");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdTimelineVideoView", "pause", null);
        snsAdTimelineVideoView.r();
        SnsMethodCalculate.markEndTimeMs("pause", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoView");
        SnsMethodCalculate.markEndTimeMs("pause", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy");
    }

    @Override // wz3.x0
    public void resume() {
        SnsMethodCalculate.markStartTimeMs("resume", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy");
        this.f161446d.m();
        SnsMethodCalculate.markEndTimeMs("resume", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy");
    }

    @Override // wz3.x0
    public void setFrameLayoutAlpha(float f16) {
        SnsMethodCalculate.markStartTimeMs("setFrameLayoutAlpha", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy");
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdTimelineVideoViewKtProxy", "setFrameLayoutAlpha " + f16, null);
        this.f161446d.setAlpha(f16);
        SnsMethodCalculate.markEndTimeMs("setFrameLayoutAlpha", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy");
    }

    @Override // wz3.x0
    public void start() {
        SnsMethodCalculate.markStartTimeMs("start", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy");
        this.f161446d.m();
        SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy");
    }

    @Override // wz3.x0
    public void stop() {
        SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy");
        this.f161446d.u();
        SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoViewKtProxy");
    }
}
