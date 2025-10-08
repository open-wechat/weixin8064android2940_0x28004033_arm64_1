package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAdBreakFrameVideoView f161072d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(SnsAdBreakFrameVideoView snsAdBreakFrameVideoView) {
        super(1);
        this.f161072d = snsAdBreakFrameVideoView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        y64.c cVar;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$seek$2$1$2");
        Throwable th6 = (Throwable) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$seek$2$1$2");
        AdAlphaPlayerView mPlayerView = this.f161072d.getMPlayerView();
        if (mPlayerView != null && (cVar = mPlayerView.f153695e) != null) {
            ((y64.f0) cVar).setOnSeekCompleteListener(null);
        }
        com.tencent.mm.sdk.platformtools.m2.e("SnsAdCoverVideoView", "seek called with Exception " + th6, th6);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$seek$2$1$2");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$seek$2$1$2");
        return f0Var;
    }
}
