package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class g0 implements kv3.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsAdBreakFrameVideoView f161275a;

    public g0(SnsAdBreakFrameVideoView snsAdBreakFrameVideoView) {
        this.f161275a = snsAdBreakFrameVideoView;
    }

    public final void a(long j16) {
        SnsMethodCalculate.markStartTimeMs("onPlayProgress", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$startPrepare$3");
        p onProgressListener = this.f161275a.getOnProgressListener();
        if (onProgressListener != null) {
            SnsMethodCalculate.markStartTimeMs("onPlayProgress", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
            xz3.i iVar = ((wz3.r) onProgressListener).f418519s;
            if (iVar != null) {
                SnsMethodCalculate.markStartTimeMs("onPlayProgress", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureLogic");
                try {
                    xz3.g gVar = iVar.f428537b;
                    if (gVar != null) {
                        gVar.B(iVar.f428538c, j16);
                    }
                } catch (Throwable th6) {
                    pw3.p.c("AdBreakFrameGestureLogic", th6);
                }
                SnsMethodCalculate.markEndTimeMs("onPlayProgress", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureLogic");
            }
            SnsMethodCalculate.markEndTimeMs("onPlayProgress", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
        }
        SnsMethodCalculate.markEndTimeMs("onPlayProgress", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$startPrepare$3");
    }
}
