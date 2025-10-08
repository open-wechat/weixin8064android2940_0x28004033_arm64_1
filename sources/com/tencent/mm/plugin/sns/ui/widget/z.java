package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;
import kotlin.Result;

/* loaded from: classes4.dex */
public final class z implements ITPPlayerListener.IOnSeekCompleteListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f161450d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsAdBreakFrameVideoView f161451e;

    public z(kotlinx.coroutines.q qVar, SnsAdBreakFrameVideoView snsAdBreakFrameVideoView) {
        this.f161450d = qVar;
        this.f161451e = snsAdBreakFrameVideoView;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnSeekCompleteListener
    public final void onSeekComplete(ITPPlayer iTPPlayer) {
        y64.c cVar;
        SnsMethodCalculate.markStartTimeMs("onSeekComplete", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$seek$2$1$1");
        Result.Companion companion = Result.INSTANCE;
        ((kotlinx.coroutines.r) this.f161450d).resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
        AdAlphaPlayerView mPlayerView = this.f161451e.getMPlayerView();
        if (mPlayerView != null && (cVar = mPlayerView.f153695e) != null) {
            ((y64.f0) cVar).setOnSeekCompleteListener(null);
        }
        SnsMethodCalculate.markEndTimeMs("onSeekComplete", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$seek$2$1$1");
    }
}
