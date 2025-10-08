package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes4.dex */
public final class e0 implements ITPPlayerListener.IOnInfoListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAdBreakFrameVideoView f161258d;

    public e0(SnsAdBreakFrameVideoView snsAdBreakFrameVideoView) {
        this.f161258d = snsAdBreakFrameVideoView;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnInfoListener
    public final void onInfo(ITPPlayer iTPPlayer, int i16, long j16, long j17, Object obj) {
        Object objM311constructorimpl;
        SnsMethodCalculate.markStartTimeMs("onInfo", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$startPrepare$1");
        if (i16 == 106) {
            if (iTPPlayer == null) {
                SnsMethodCalculate.markEndTimeMs("onInfo", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$startPrepare$1");
                return;
            }
            SnsAdBreakFrameVideoView snsAdBreakFrameVideoView = this.f161258d;
            try {
                Result.Companion companion = Result.INSTANCE;
                SnsAdBreakFrameVideoView.e(snsAdBreakFrameVideoView);
                objM311constructorimpl = Result.m311constructorimpl(oh5.f0.f319900a);
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            if (Result.m317isFailureimpl(objM311constructorimpl)) {
                pw3.p.c("catching_tag", Result.m314exceptionOrNullimpl(objM311constructorimpl));
            }
            Result.m317isFailureimpl(objM311constructorimpl);
        }
        SnsMethodCalculate.markEndTimeMs("onInfo", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$startPrepare$1");
    }
}
